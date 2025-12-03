package com.example.mathquiz;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mathquiz.models.Question;
import com.example.mathquiz.utils.ExpressionEvaluator;
import com.example.mathquiz.utils.QuestionGenerator;
import com.example.mathquiz.utils.ScoreManager;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // Vues principales
    private TextView tvScore, tvCombo, tvResultatCible, tvCalcul;
    private LinearLayout layoutNombres;
    private Button btnValider, btnNouveau, btnSolution;
    private Button btnNiveauFacile, btnNiveauMoyen, btnNiveauDifficile, btnNiveauExpert;
    private ImageView btnStats;

    // Boutons d'opération
    private Button btnPlus, btnMoins, btnFois, btnDiviser;
    private Button btnParentheseOuv, btnParentheseFerm, btnEffacer;

    // Logique du jeu
    private QuestionGenerator questionGenerator;
    private ScoreManager scoreManager;
    private Question questionActuelle;
    private int niveauActuel;
    private List<Button> boutonsNombres;
    private List<Integer> nombresUtilises;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initialiserVues();
        initialiserLogique();
        configurerEvenements();
        genererNouvelleQuestion();
    }

    private void initialiserVues() {
        // Stats et navigation
        tvScore = findViewById(R.id.tvScore);
        tvCombo = findViewById(R.id.tvCombo);
        btnStats = findViewById(R.id.btnStats);

        // Niveaux
        btnNiveauFacile = findViewById(R.id.btnNiveauFacile);
        btnNiveauMoyen = findViewById(R.id.btnNiveauMoyen);
        btnNiveauDifficile = findViewById(R.id.btnNiveauDifficile);
        btnNiveauExpert = findViewById(R.id.btnNiveauExpert);

        // Question
        layoutNombres = findViewById(R.id.layoutNombres);
        tvResultatCible = findViewById(R.id.tvResultatCible);
        tvCalcul = findViewById(R.id.tvCalcul);

        // Boutons d'opération
        btnPlus = findViewById(R.id.btnPlus);
        btnMoins = findViewById(R.id.btnMoins);
        btnFois = findViewById(R.id.btnFois);
        btnDiviser = findViewById(R.id.btnDiviser);
        btnParentheseOuv = findViewById(R.id.btnParentheseOuv);
        btnParentheseFerm = findViewById(R.id.btnParentheseFerm);
        btnEffacer = findViewById(R.id.btnEffacer);

        // Actions
        btnValider = findViewById(R.id.btnValider);
        btnNouveau = findViewById(R.id.btnNouveau);
        btnSolution = findViewById(R.id.btnSolution);
    }

    private void initialiserLogique() {
        questionGenerator = new QuestionGenerator();
        scoreManager = new ScoreManager(this);
        boutonsNombres = new ArrayList<>();
        nombresUtilises = new ArrayList<>();
        niveauActuel = QuestionGenerator.NIVEAU_FACILE;

        mettreAJourAffichageScore();
    }

    private void configurerEvenements() {
        // Sélection du niveau
        btnNiveauFacile.setOnClickListener(v -> changerNiveau(QuestionGenerator.NIVEAU_FACILE));
        btnNiveauMoyen.setOnClickListener(v -> changerNiveau(QuestionGenerator.NIVEAU_MOYEN));
        btnNiveauDifficile.setOnClickListener(v -> changerNiveau(QuestionGenerator.NIVEAU_DIFFICILE));
        btnNiveauExpert.setOnClickListener(v -> changerNiveau(QuestionGenerator.NIVEAU_EXPERT));

        // Navigation vers stats
        btnStats.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, StatsActivity.class);
            startActivity(intent);
        });

        // Boutons d'opération
        btnPlus.setOnClickListener(v -> ajouterAuCalcul(" + "));
        btnMoins.setOnClickListener(v -> ajouterAuCalcul(" - "));
        btnFois.setOnClickListener(v -> ajouterAuCalcul(" × "));
        btnDiviser.setOnClickListener(v -> ajouterAuCalcul(" ÷ "));
        btnParentheseOuv.setOnClickListener(v -> ajouterAuCalcul("("));
        btnParentheseFerm.setOnClickListener(v -> ajouterAuCalcul(")"));
        btnEffacer.setOnClickListener(v -> effacerCalcul());

        // Actions principales
        btnValider.setOnClickListener(v -> validerReponse());
        btnNouveau.setOnClickListener(v -> genererNouvelleQuestion());
        btnSolution.setOnClickListener(v -> afficherSolution());
    }

    private void changerNiveau(int niveau) {
        niveauActuel = niveau;

        // Mise à jour visuelle des boutons
        resetBoutonsNiveau();
        switch (niveau) {
            case QuestionGenerator.NIVEAU_FACILE:
                btnNiveauFacile.setAlpha(1.0f);
                break;
            case QuestionGenerator.NIVEAU_MOYEN:
                btnNiveauMoyen.setAlpha(1.0f);
                break;
            case QuestionGenerator.NIVEAU_DIFFICILE:
                btnNiveauDifficile.setAlpha(1.0f);
                break;
            case QuestionGenerator.NIVEAU_EXPERT:
                btnNiveauExpert.setAlpha(1.0f);
                break;
        }

        genererNouvelleQuestion();
    }

    private void resetBoutonsNiveau() {
        btnNiveauFacile.setAlpha(0.5f);
        btnNiveauMoyen.setAlpha(0.5f);
        btnNiveauDifficile.setAlpha(0.5f);
        btnNiveauExpert.setAlpha(0.5f);
    }

    private void genererNouvelleQuestion() {
        questionActuelle = questionGenerator.genererQuestion(niveauActuel);
        nombresUtilises.clear();
        tvCalcul.setText("");

        afficherQuestion();
    }

    private void afficherQuestion() {
        // Afficher le résultat cible
        tvResultatCible.setText(String.valueOf(questionActuelle.getResultatCible()));

        // Créer les boutons pour les nombres
        layoutNombres.removeAllViews();
        boutonsNombres.clear();

        for (int nombre : questionActuelle.getNombres()) {
            Button btnNombre = creerBoutonNombre(nombre);
            layoutNombres.addView(btnNombre);
            boutonsNombres.add(btnNombre);
        }
    }

    private Button creerBoutonNombre(int nombre) {
        Button btn = new Button(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                0,
                (int) getResources().getDimension(R.dimen.nombre_chip_height),
                1.0f
        );
        params.setMargins(8, 0, 8, 0);
        btn.setLayoutParams(params);
        btn.setText(String.valueOf(nombre));
        btn.setTextSize(32);
        btn.setTextColor(Color.WHITE);
        btn.setBackgroundColor(Color.parseColor("#6750A4"));

        btn.setOnClickListener(v -> {
            if (!nombresUtilises.contains(nombre)) {
                ajouterAuCalcul(String.valueOf(nombre));
                nombresUtilises.add(nombre);
                btn.setAlpha(0.3f);
                btn.setEnabled(false);
            }
        });

        return btn;
    }

    private void ajouterAuCalcul(String texte) {
        String calculActuel = tvCalcul.getText().toString();
        tvCalcul.setText(calculActuel + texte);
    }

    private void effacerCalcul() {
        tvCalcul.setText("");
        nombresUtilises.clear();

        // Réactiver tous les boutons de nombres
        for (Button btn : boutonsNombres) {
            btn.setAlpha(1.0f);
            btn.setEnabled(true);
        }
    }

    private void validerReponse() {
        String calcul = tvCalcul.getText().toString().trim();

        if (calcul.isEmpty()) {
            Toast.makeText(this, "Entrez un calcul !", Toast.LENGTH_SHORT).show();
            return;
        }

        // Vérifier si tous les nombres sont utilisés
        if (!ExpressionEvaluator.tousNombresUtilises(calcul, questionActuelle.getNombres())) {
            Toast.makeText(this, getString(R.string.utiliser_tous_nombres), Toast.LENGTH_SHORT).show();
            return;
        }

        // Vérifier si l'expression est valide
        if (!ExpressionEvaluator.estValide(calcul)) {
            Toast.makeText(this, getString(R.string.calcul_invalide), Toast.LENGTH_SHORT).show();
            return;
        }

        // Évaluer l'expression
        Integer resultat = ExpressionEvaluator.evaluer(calcul);

        if (resultat == null) {
            Toast.makeText(this, getString(R.string.calcul_invalide), Toast.LENGTH_SHORT).show();
            return;
        }

        // Vérifier si le résultat est correct
        if (resultat == questionActuelle.getResultatCible()) {
            reponseCorrecte();
        } else {
            reponseIncorrecte();
        }
    }

    private void reponseCorrecte() {
        long temps = questionActuelle.getTempsPasse();
        scoreManager.enregistrerReponseCorrecte(niveauActuel, temps);

        // Animation de succès
        tvCalcul.setTextColor(Color.parseColor("#4CAF50"));

        afficherDialogue(
                "🎉 " + getString(R.string.bravo),
                "Temps : " + temps + "s\n\nScore gagné : +" +
                        (100 * niveauActuel * scoreManager.getComboActuel()),
                true
        );

        mettreAJourAffichageScore();
    }

    private void reponseIncorrecte() {
        scoreManager.enregistrerReponseIncorrecte();

        // Animation d'erreur
        tvCalcul.setTextColor(Color.parseColor("#F44336"));

        afficherDialogue(
                "❌ " + getString(R.string.dommage),
                "La bonne réponse était :\n" + questionActuelle.getSolution(),
                false
        );

        mettreAJourAffichageScore();
    }

    private void afficherDialogue(String titre, String message, boolean succes) {
        new AlertDialog.Builder(this)
                .setTitle(titre)
                .setMessage(message)
                .setPositiveButton("Continuer", (dialog, which) -> {
                    tvCalcul.setTextColor(Color.parseColor("#1C1B1F"));
                    genererNouvelleQuestion();
                })
                .setCancelable(false)
                .show();
    }

    private void afficherSolution() {
        new AlertDialog.Builder(this)
                .setTitle("💡 Solution")
                .setMessage(questionActuelle.getSolution())
                .setPositiveButton("OK", null)
                .setNegativeButton("Nouvelle question", (dialog, which) -> genererNouvelleQuestion())
                .show();
    }

    private void mettreAJourAffichageScore() {
        tvScore.setText(getString(R.string.score_actuel, scoreManager.getScoreActuel()));
        tvCombo.setText(getString(R.string.combo, scoreManager.getComboActuel()));
    }

    @Override
    protected void onResume() {
        super.onResume();
        mettreAJourAffichageScore();
    }
}