package com.example.mathquiz;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mathquiz.utils.ScoreManager;

public class StatsActivity extends AppCompatActivity {

    private TextView tvScoreSession, tvQuestionsSession, tvTauxSession;
    private TextView tvScoreTotal, tvQuestionsTotal, tvTauxTotal;
    private TextView tvMeilleurCombo, tvTempsMoyen;
    private Button btnReinitialiser;
    private ImageView btnRetour;

    private ScoreManager scoreManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);

        initialiserVues();
        scoreManager = new ScoreManager(this);
        afficherStatistiques();
        configurerEvenements();
    }

    private void initialiserVues() {
        // Stats de session
        tvScoreSession = findViewById(R.id.tvScoreSession);
        tvQuestionsSession = findViewById(R.id.tvQuestionsSession);
        tvTauxSession = findViewById(R.id.tvTauxSession);

        // Stats globales
        tvScoreTotal = findViewById(R.id.tvScoreTotal);
        tvQuestionsTotal = findViewById(R.id.tvQuestionsTotal);
        tvTauxTotal = findViewById(R.id.tvTauxTotal);
        tvMeilleurCombo = findViewById(R.id.tvMeilleurCombo);
        tvTempsMoyen = findViewById(R.id.tvTempsMoyen);

        // Boutons
        btnReinitialiser = findViewById(R.id.btnReinitialiser);
        btnRetour = findViewById(R.id.btnRetour);
    }

    @SuppressLint("SetTextI18n")
    private void afficherStatistiques() {
        // Stats de session
        tvScoreSession.setText(String.valueOf(scoreManager.getScoreActuel()));
        tvQuestionsSession.setText(String.valueOf(scoreManager.getQuestionsRepondues()));
        System.err.println("LE SCORE DE LA SESSION");
        System.err.println(scoreManager.getQuestionsRepondues());
        tvTauxSession.setText(scoreManager.getTauxReussite() + "%");

        // Stats globales
        tvScoreTotal.setText(String.valueOf(scoreManager.getScoreTotal()));
        tvQuestionsTotal.setText(String.valueOf(scoreManager.getQuestionsTotal()));
        tvTauxTotal.setText(scoreManager.getTauxReussiteTotal() + "%");
        tvMeilleurCombo.setText("x" + scoreManager.getMeilleurCombo());
        tvTempsMoyen.setText(scoreManager.getTempsMoyen() + "s");
    }

    private void configurerEvenements() {
        btnRetour.setOnClickListener(v -> finish());

        btnReinitialiser.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("⚠️ Attention")
                    .setMessage("Voulez-vous vraiment réinitialiser toutes vos statistiques ? Cette action est irréversible.")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        scoreManager.reinitialiserToutesStats();
                        afficherStatistiques();
                    })
                    .setNegativeButton("Non", null)
                    .show();
        });
    }
}