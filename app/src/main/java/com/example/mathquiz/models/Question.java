package com.example.mathquiz.models;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * Classe représentant une question du quiz
 */
@RequiredArgsConstructor
@Getter
@Setter
public class Question {
    private List<Integer> nombres;
    private int resultatCible;
    private String solution;
    private long tempsDebut;
    private boolean repondue;
    private boolean correcte;
    private int niveau;

    public Question(List<Integer> nombres, int resultatCible, String solution, int niveau) {
        this.nombres = new ArrayList<>(nombres);
        this.resultatCible = resultatCible;
        this.solution = solution;
        this.niveau = niveau;
        this.tempsDebut = System.currentTimeMillis();
        this.repondue = false;
        this.correcte = false;
    }

    // Getters
    public List<Integer> getNombres() {
        return new ArrayList<>(nombres);
    }

    public int getResultatCible() {
        return resultatCible;
    }

    public String getSolution() {
        return solution;
    }

    public long getTempsDebut() {
        return tempsDebut;
    }

    public boolean isRepondue() {
        return repondue;
    }

    public boolean isCorrecte() {
        return correcte;
    }

    public int getNiveau() {
        return niveau;
    }

    // Setters
    public void setRepondue(boolean repondue) {
        this.repondue = repondue;
    }

    public void setCorrecte(boolean correcte) {
        this.correcte = correcte;
    }

    // Méthode utilitaire
    public long getTempsPasse() {
        return (System.currentTimeMillis() - tempsDebut) / 1000; // en secondes
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nombres.size(); i++) {
            sb.append(nombres.get(i));
            if (i < nombres.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(" → ").append(resultatCible);
        return sb.toString();
    }
}