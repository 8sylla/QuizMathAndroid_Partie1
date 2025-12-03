package com.example.mathquiz.utils;

import android.content.Context;
import android.content.SharedPreferences;

import lombok.Getter;
import lombok.Setter;

/**
 * Gestionnaire de score et statistiques
 */

public class ScoreManager {
    private static final String PREFS_NAME = "MathQuizPrefs";
    private static final String KEY_SCORE_TOTAL = "score_total";
    private static final String KEY_QUESTIONS_TOTAL = "questions_total";
    private static final String KEY_BONNES_REPONSES = "bonnes_reponses";
    private static final String KEY_MEILLEUR_COMBO = "meilleur_combo";
    private static final String KEY_TEMPS_TOTAL = "temps_total";

    private SharedPreferences prefs;
    private int scoreActuel;
    private int comboActuel;
    private int questionsRepondues;
    private int bonnesReponses;

    public ScoreManager(Context context) {
        this.prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.scoreActuel = 0;
        this.comboActuel = 0;
        this.questionsRepondues = 0;
        this.bonnesReponses = 0;
    }

    /**
     * Enregistre une réponse correcte
     */
    public void enregistrerReponseCorrecte(int niveau, long tempsSeconde) {
        questionsRepondues++;
        bonnesReponses++;
        comboActuel++;

        // Calcul du score basé sur le niveau et le temps
        int scoreBase = 100;
        int multiplicateurNiveau = niveau;
        int multiplicateurCombo = Math.min(comboActuel, 10); // Max x10
        int bonus = Math.max(0, 50 - (int)tempsSeconde); // Bonus de rapidité

        int pointsGagnes = (scoreBase * multiplicateurNiveau * multiplicateurCombo) + bonus;
        scoreActuel += pointsGagnes;

        // Sauvegarder le meilleur combo
        int meilleurCombo = prefs.getInt(KEY_MEILLEUR_COMBO, 0);
        if (comboActuel > meilleurCombo) {
            prefs.edit().putInt(KEY_MEILLEUR_COMBO, comboActuel).apply();
        }

        // Mise à jour des stats globales
        sauvegarderStats(tempsSeconde);
    }

    /**
     * Enregistre une réponse incorrecte
     */
    public void enregistrerReponseIncorrecte() {
        questionsRepondues++;
        comboActuel = 0; // Reset du combo

        // Mise à jour des stats globales
        sauvegarderStats(0);
    }

    /**
     * Sauvegarde les statistiques
     */
    private void sauvegarderStats(long tempsSeconde) {
        SharedPreferences.Editor editor = prefs.edit();

        // Score total cumulé
        int scoreTotal = prefs.getInt(KEY_SCORE_TOTAL, 0);
        editor.putInt(KEY_SCORE_TOTAL, scoreTotal + scoreActuel);

        // Questions totales
        int questionsTotal = prefs.getInt(KEY_QUESTIONS_TOTAL, 0);
        editor.putInt(KEY_QUESTIONS_TOTAL, questionsTotal + 1);

        // Bonnes réponses totales
        int bonnesReponsesTotal = prefs.getInt(KEY_BONNES_REPONSES, 0);
        if (comboActuel > 0) { // Si la dernière réponse était correcte
            editor.putInt(KEY_BONNES_REPONSES, bonnesReponsesTotal + 1);
        }

        // Temps total
        long tempsTotal = prefs.getLong(KEY_TEMPS_TOTAL, 0);
        editor.putLong(KEY_TEMPS_TOTAL, tempsTotal + tempsSeconde);

        editor.apply();
    }

    /**
     * Réinitialise la session actuelle
     */
    public void reinitialiserSession() {
        scoreActuel = 0;
        comboActuel = 0;
        questionsRepondues = 0;
        bonnesReponses = 0;
    }

    /**
     * Réinitialise toutes les statistiques
     */
    public void reinitialiserToutesStats() {
        prefs.edit().clear().apply();
        reinitialiserSession();
    }

    // Getters pour les stats de session
    public int getScoreActuel() {
        return scoreActuel;
    }

    public int getComboActuel() {
        return comboActuel;
    }

    public int getQuestionsRepondues() {
        return questionsRepondues;
    }

    public int getBonnesReponses() {
        return bonnesReponses;
    }

    public int getTauxReussite() {
        if (questionsRepondues == 0) return 0;
        return (bonnesReponses * 100) / questionsRepondues;
    }

    // Getters pour les stats globales
    public int getScoreTotal() {
        return prefs.getInt(KEY_SCORE_TOTAL, 0);
    }

    public int getQuestionsTotal() {
        return prefs.getInt(KEY_QUESTIONS_TOTAL, 0);
    }

    public int getBonnesReponsesTotal() {
        return prefs.getInt(KEY_BONNES_REPONSES, 0);
    }

    public int getMeilleurCombo() {
        return prefs.getInt(KEY_MEILLEUR_COMBO, 0);
    }

    public int getTauxReussiteTotal() {
        int total = getQuestionsTotal();
        if (total == 0) return 0;
        return (getBonnesReponsesTotal() * 100) / total;
    }

    public long getTempsMoyen() {
        int total = getQuestionsTotal();
        if (total == 0) return 0;
        return prefs.getLong(KEY_TEMPS_TOTAL, 0) / total;
    }
}