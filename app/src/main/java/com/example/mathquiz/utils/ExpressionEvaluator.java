package com.example.mathquiz.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * Évaluateur d'expressions mathématiques
 */
public class ExpressionEvaluator {

    /**
     * Évalue une expression mathématique
     * @param expression L'expression à évaluer (ex: "5 + 3 × 2")
     * @return Le résultat de l'évaluation, ou null si l'expression est invalide
     */
    public static Integer evaluer(String expression) {
        try {
            expression = expression.replace("×", "*").replace("÷", "/");
            return (int) evaluerExpression(expression);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Évalue une expression avec gestion de la priorité des opérations
     */
    private static double evaluerExpression(String expression) {
        char[] tokens = expression.toCharArray();

        Stack<Double> valeurs = new Stack<>();
        Stack<Character> operateurs = new Stack<>();

        for (int i = 0; i < tokens.length; i++) {
            // Ignorer les espaces
            if (tokens[i] == ' ') {
                continue;
            }

            // Si c'est un nombre
            if (Character.isDigit(tokens[i])) {
                StringBuilder sb = new StringBuilder();
                while (i < tokens.length && (Character.isDigit(tokens[i]) || tokens[i] == '.')) {
                    sb.append(tokens[i++]);
                }
                i--;
                valeurs.push(Double.parseDouble(sb.toString()));
            }
            // Si c'est une parenthèse ouvrante
            else if (tokens[i] == '(') {
                operateurs.push(tokens[i]);
            }
            // Si c'est une parenthèse fermante
            else if (tokens[i] == ')') {
                while (operateurs.peek() != '(') {
                    valeurs.push(appliquerOperation(operateurs.pop(), valeurs.pop(), valeurs.pop()));
                }
                operateurs.pop();
            }
            // Si c'est un opérateur
            else if (tokens[i] == '+' || tokens[i] == '-' || tokens[i] == '*' || tokens[i] == '/') {
                while (!operateurs.empty() && priorite(tokens[i]) <= priorite(operateurs.peek())) {
                    valeurs.push(appliquerOperation(operateurs.pop(), valeurs.pop(), valeurs.pop()));
                }
                operateurs.push(tokens[i]);
            }
        }

        // Appliquer les opérations restantes
        while (!operateurs.empty()) {
            valeurs.push(appliquerOperation(operateurs.pop(), valeurs.pop(), valeurs.pop()));
        }

        return valeurs.pop();
    }

    /**
     * Détermine la priorité d'un opérateur
     */
    private static int priorite(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
        }
        return -1;
    }

    /**
     * Applique une opération sur deux valeurs
     */
    private static double appliquerOperation(char op, double b, double a) {
        switch (op) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b == 0) {
                    throw new ArithmeticException("Division par zéro");
                }
                return a / b;
        }
        return 0;
    }

    /**
     * Vérifie si tous les nombres donnés sont utilisés dans l'expression
     */
    public static boolean tousNombresUtilises(String expression, List<Integer> nombres) {
        // Extraire tous les nombres de l'expression
        List<Integer> nombresUtilises = new ArrayList<>();
        String[] parties = expression.split("[+\\-×÷()\\s]+");

        for (String partie : parties) {
            if (!partie.isEmpty() && partie.matches("\\d+")) {
                nombresUtilises.add(Integer.parseInt(partie));
            }
        }

        // Vérifier que tous les nombres donnés sont utilisés exactement une fois
        List<Integer> nombresRestants = new ArrayList<>(nombres);
        for (Integer nombre : nombresUtilises) {
            if (!nombresRestants.remove(nombre)) {
                return false; // Nombre utilisé mais pas dans la liste, ou utilisé plusieurs fois
            }
        }

        return nombresRestants.isEmpty(); // Tous les nombres ont été utilisés
    }

    /**
     * Vérifie si une expression est valide
     */
    public static boolean estValide(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            return false;
        }

        // Vérifier l'équilibre des parenthèses
        int compteur = 0;
        for (char c : expression.toCharArray()) {
            if (c == '(') compteur++;
            if (c == ')') compteur--;
            if (compteur < 0) return false;
        }

        return compteur == 0;
    }
}