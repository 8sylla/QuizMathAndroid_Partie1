package com.example.mathquiz.utils;

import com.example.mathquiz.models.Question;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Générateur de questions mathématiques selon le niveau de difficulté
 */
public class QuestionGenerator {
    private Random random;

    // Niveaux de difficulté
    public static final int NIVEAU_FACILE = 1;
    public static final int NIVEAU_MOYEN = 2;
    public static final int NIVEAU_DIFFICILE = 3;
    public static final int NIVEAU_EXPERT = 4;

    public QuestionGenerator() {
        this.random = new Random();
    }

    /**
     * Génère une question selon le niveau choisi
     */
    public Question genererQuestion(int niveau) {
        switch (niveau) {
            case NIVEAU_MOYEN:
                return genererQuestionMoyen();
            case NIVEAU_DIFFICILE:
                return genererQuestionDifficile();
            case NIVEAU_EXPERT:
                return genererQuestionExpert();
            default:
                return genererQuestionFacile();
        }
    }

    /**
     * Niveau Facile : 2 nombres, addition ou soustraction simple
     */
    private Question genererQuestionFacile() {
        List<Integer> nombres = new ArrayList<>();
        int a = random.nextInt(20) + 5;  // 5-24
        int b = random.nextInt(15) + 5;  // 5-19

        nombres.add(a);
        nombres.add(b);

        // Opération aléatoire
        boolean isAddition = random.nextBoolean();
        int resultat;
        String solution;

        if (isAddition) {
            resultat = a + b;
            solution = a + " + " + b + " = " + resultat;
        } else {
            resultat = a - b;
            solution = a + " - " + b + " = " + resultat;
        }

        return new Question(nombres, resultat, solution, NIVEAU_FACILE);
    }

    /**
     * Niveau Moyen : 2-3 nombres, opérations multiples
     */
    private Question genererQuestionMoyen() {
        List<Integer> nombres = new ArrayList<>();
        boolean troiNombres = random.nextBoolean();

        if (troiNombres) {
            // 3 nombres
            int a = random.nextInt(15) + 5;
            int b = random.nextInt(10) + 2;
            int c = random.nextInt(10) + 2;

            nombres.add(a);
            nombres.add(b);
            nombres.add(c);

            // Exemple : a + b * c
            int type = random.nextInt(3);
            int resultat;
            String solution;

            switch (type) {
                case 0: // a + b * c
                    resultat = a + b * c;
                    solution = a + " + " + b + " × " + c + " = " + resultat;
                    break;
                case 1: // (a + b) * c
                    resultat = (a + b) * c;
                    solution = "(" + a + " + " + b + ") × " + c + " = " + resultat;
                    break;
                default: // a * b + c
                    resultat = a * b + c;
                    solution = a + " × " + b + " + " + c + " = " + resultat;
            }

            return new Question(nombres, resultat, solution, NIVEAU_MOYEN);
        } else {
            // 2 nombres avec multiplication
            int a = random.nextInt(12) + 3;
            int b = random.nextInt(10) + 2;

            nombres.add(a);
            nombres.add(b);

            int resultat = a * b;
            String solution = a + " × " + b + " = " + resultat;

            return new Question(nombres, resultat, solution, NIVEAU_MOYEN);
        }
    }

    /**
     * Niveau Difficile : 3 nombres, opérations complexes
     */
    private Question genererQuestionDifficile() {
        List<Integer> nombres = new ArrayList<>();

        int a = random.nextInt(20) + 10;
        int b = random.nextInt(8) + 2;
        int c = random.nextInt(12) + 3;

        nombres.add(a);
        nombres.add(b);
        nombres.add(c);

        int type = random.nextInt(4);
        int resultat;
        String solution;

        switch (type) {
            case 0: // (a - b) * c
                resultat = (a - b) * c;
                solution = "(" + a + " - " + b + ") × " + c + " = " + resultat;
                break;
            case 1: // a * b - c
                resultat = a * b - c;
                solution = a + " × " + b + " - " + c + " = " + resultat;
                break;
            case 2: // a + b * c
                resultat = a + b * c;
                solution = a + " + " + b + " × " + c + " = " + resultat;
                break;
            default: // (a + b) * c - a
                resultat = (a + b) * c - a;
                solution = "(" + a + " + " + b + ") × " + c + " - " + a + " = " + resultat;
        }

        return new Question(nombres, resultat, solution, NIVEAU_DIFFICILE);
    }

    /**
     * Niveau Expert : 3-4 nombres, toutes opérations
     */
    private Question genererQuestionExpert() {
        List<Integer> nombres = new ArrayList<>();

        int a = random.nextInt(25) + 10;
        int b = random.nextInt(10) + 2;
        int c = random.nextInt(15) + 5;

        nombres.add(a);
        nombres.add(b);
        nombres.add(c);

        // Parfois ajouter un 4ème nombre
        if (random.nextBoolean()) {
            int d = random.nextInt(8) + 2;
            nombres.add(d);
        }

        int type = random.nextInt(3);
        int resultat;
        String solution;

        if (nombres.size() == 4) {
            int d = nombres.get(3);
            switch (type) {
                case 0: // (a + b) * c - d
                    resultat = (a + b) * c - d;
                    solution = "(" + a + " + " + b + ") × " + c + " - " + d + " = " + resultat;
                    break;
                case 1: // a * b + c * d
                    resultat = a * b + c * d;
                    solution = a + " × " + b + " + " + c + " × " + d + " = " + resultat;
                    break;
                default: // (a - b) * (c + d)
                    resultat = (a - b) * (c + d);
                    solution = "(" + a + " - " + b + ") × (" + c + " + " + d + ") = " + resultat;
            }
        } else {
            switch (type) {
                case 0: // a * (b + c) - b
                    resultat = a * (b + c) - b;
                    solution = a + " × (" + b + " + " + c + ") - " + b + " = " + resultat;
                    break;
                case 1: // (a * b) + (c * b)
                    resultat = (a * b) + (c * b);
                    solution = "(" + a + " × " + b + ") + (" + c + " × " + b + ") = " + resultat;
                    break;
                default: // a * b - c * b
                    resultat = a * b - c * b;
                    solution = a + " × " + b + " - " + c + " × " + b + " = " + resultat;
            }
        }

        return new Question(nombres, resultat, solution, NIVEAU_EXPERT);
    }
}