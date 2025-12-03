# 🎮 MathQuiz Pro - Application Android

![Version](https://img.shields.io/badge/version-2.0-blue)
![Android](https://img.shields.io/badge/platform-Android-green)
![Java](https://img.shields.io/badge/language-Java-orange)
![Material Design](https://img.shields.io/badge/design-Material%203-purple)

Une application Android éducative et ludique pour s'entraîner au calcul mental avec un système de score, de niveaux de difficulté et de statistiques détaillées.


---

## 🎯 Présentation

**MathQuiz Pro** est une application de quiz mathématique qui propose un défi stimulant : le joueur reçoit **2 à 4 nombres** et un **résultat cible**. Il doit trouver la bonne combinaison d'opérations (+, -, ×, ÷) et éventuellement de parenthèses pour obtenir le résultat demandé.

### Exemple de Question
```
Nombres disponibles : 5, 3, 2
Résultat cible : 13

Solution possible : 5 × 3 - 2 = 13
```

---

## 🔄 Changements par rapport au Cahier des Charges Initial

### ❌ Problèmes Identifiés dans le Cahier des Charges Original

1. **Manque d'Interactivité**
    - L'ancienne version ne proposait qu'un simple affichage de résultat après clic
    - Pas de véritable défi cognitif ou de réflexion
    - Absence de mécanisme de validation des connaissances

2. **Pas de Test de Connaissance**
    - Le joueur cliquait simplement sur un bouton pour voir le résultat
    - Aucune évaluation des compétences mathématiques
    - Pas de feedback constructif

3. **Expérience Limitée**
    - Pas de progression ou de sentiment d'accomplissement
    - Interface basique sans engagement utilisateur
    - Absence de motivation pour continuer à jouer

### ✅ Changements Apportés

#### 1. **Nouvelle Logique de Jeu - Résolution de Problèmes**

**Avant** :
```
Nombres : 5, 3
Clic sur "+" → Affiche 8
```

**Maintenant** :
```
Nombres : 5, 3, 2
Résultat cible : 13
Joueur doit trouver : 5 × 3 - 2 = 13
```

**Justification** :
- Stimule la réflexion et la logique mathématique
- Développe les compétences en résolution de problèmes
- Rend le jeu plus engageant et éducatif

#### 2. **Système de Score Avancé**

- **Score de base** : 100 points par question
- **Multiplicateur de niveau** : x1 à x4 selon la difficulté
- **Combo** : jusqu'à x10 pour les réponses consécutives correctes
- **Bonus de rapidité** : points supplémentaires selon le temps

**Formule** :
```
Points = (100 × Niveau × Combo) + Bonus Rapidité
```

**Justification** :
- Encourage la régularité et la concentration
- Récompense la performance et la rapidité
- Crée une motivation intrinsèque pour s'améliorer

#### 3. **Quatre Niveaux de Difficulté**

| Niveau | Nombres | Opérations | Exemple |
|--------|---------|------------|---------|
| **Facile** | 2 | +, - | 15 + 8 = 23 |
| **Moyen** | 2-3 | +, -, × | 5 + 3 × 2 = 11 |
| **Difficile** | 3 | +, -, ×, () | (12 - 3) × 2 = 18 |
| **Expert** | 3-4 | Toutes | (5 + 3) × 2 - 4 = 12 |

**Justification** :
- Adapté à tous les niveaux (enfants, adolescents, adultes)
- Progression pédagogique naturelle
- Maintient l'intérêt par le défi croissant

#### 4. **Système de Statistiques Complet**

**Stats de Session** :
- Score actuel
- Questions répondues
- Taux de réussite

**Stats Globales** :
- Score total cumulé
- Nombre total de questions
- Meilleur combo atteint
- Temps moyen de réponse
- Taux de réussite global

**Justification** :
- Permet au joueur de suivre sa progression
- Identifie les points d'amélioration
- Motive à battre ses propres records

#### 5. **Interface Material Design 3**

- Design moderne et épuré
- Utilisation de CardView pour la hiérarchie visuelle
- Couleurs cohérentes selon les opérations
- Animations de feedback
- Expérience utilisateur fluide

**Justification** :
- Interface professionnelle et attrayante
- Facilite la navigation et la compréhension
- Rend l'application agréable à utiliser

---

## ✨ Fonctionnalités

### Fonctionnalités Principales

✅ **Génération Intelligente de Questions**
- Algorithmes adaptatifs selon le niveau
- Garantie de solutions existantes
- Variété des opérations

✅ **Validation Mathématique Avancée**
- Évaluateur d'expressions avec priorité des opérations
- Vérification de l'utilisation de tous les nombres
- Gestion des parenthèses et de la syntaxe

✅ **Système de Score Dynamique**
- Points basés sur niveau, combo et rapidité
- Sauvegarde persistante avec SharedPreferences
- Statistiques détaillées

✅ **4 Niveaux de Difficulté**
- Progression graduelle
- Adaptation à tous les âges
- Challenges variés

✅ **Interface Intuitive**
- Clavier d'opérations intégré
- Sélection visuelle des nombres
- Feedback immédiat

✅ **Historique et Statistiques**
- Écran dédié aux performances
- Visualisation de la progression
- Possibilité de réinitialisation

---

## 🏗️ Architecture du Projet

### Structure des Dossiers

```
com.example.mathquiz/
├── models/
│   └── Question.java              # Modèle de données pour une question
├── utils/
│   ├── QuestionGenerator.java     # Générateur de questions
│   ├── ScoreManager.java          # Gestion du score
│   └── ExpressionEvaluator.java   # Évaluateur mathématique
├── MainActivity.java              # Activité principale
└── StatsActivity.java             # Activité des statistiques

res/
├── layout/
│   ├── activity_main.xml          # Interface principale
│   └── activity_stats.xml         # Interface des stats
├── values/
│   ├── strings.xml                # Textes de l'application
│   ├── colors.xml                 # Palette de couleurs
│   └── dimens.xml                 # Dimensions standardisées
```

### Diagramme de Classes (Grande Abstraction)



![Diagramme de Classes](./screenshots/Diagramme%20sans%20nom.drawio%20(2).png)


### Flux de Données

```
1. Sélection Niveau → QuestionGenerator
2. Question Générée → Affichage UI
3. Saisie Utilisateur → ExpressionEvaluator
4. Validation → ScoreManager
5. Mise à jour Score → UI + SharedPreferences
```

---

## 📱 Installation

### Prérequis

- **Android Studio** : Arctic Fox (2020.3.1) ou supérieur
- **JDK** : Version 17 ou supérieure
- **Android SDK** : API 24 (Android 7.0) minimum

### Étapes d'Installation

1. **Cloner le Repository**
```bash
git clone https://github.com/8sylla/QuizMathAndroid_Partie1.git
cd QuizMathAndroid_Partie1
```

2. **Ouvrir dans Android Studio**
```
File → Open → Sélectionner le dossier du projet
```

3. **Synchroniser Gradle**
```
Tools → Android → Sync Project with Gradle Files
```

4. **Lancer l'Application**
- Connecter un appareil Android ou lancer un émulateur
- Cliquer sur Run (▶️)

---

## 🎮 Utilisation

### Démarrage

1. **Choisir un Niveau**
    - Tapez sur un bouton de niveau (Facile, Moyen, Difficile, Expert)
    - Le niveau sélectionné s'illumine

2. **Observer la Question**
    - Les nombres disponibles sont affichés en haut
    - Le résultat cible apparaît en grand au centre

3. **Construire Votre Calcul**
    - Tapez sur les nombres dans l'ordre souhaité
    - Utilisez les boutons d'opération (+, -, ×, ÷)
    - Ajoutez des parenthèses si nécessaire

4. **Valider**
    - Appuyez sur "Valider" pour vérifier votre réponse
    - Un dialogue indique si c'est correct ou non

5. **Continuer**
    - Cliquez sur "Nouveau Défi" pour une nouvelle question
    - Consultez vos statistiques via l'icône en haut à droite

### Astuces de Jeu

💡 **Pour Maximiser Votre Score** :
- Répondez rapidement (bonus de rapidité)
- Maintenez un combo élevé (pas d'erreurs)
- Progressez dans les niveaux

🎯 **Stratégies** :
- Commencez par les multiplications/divisions
- Utilisez les parenthèses pour forcer la priorité
- Vérifiez toujours que tous les nombres sont utilisés

---

## 📸 Captures d'Écran

### Écran Principal

![Écran Principal](./screenshots/Screenshot_20251203_163309.png)

### Écran des Statistiques

![Écran des Statistiques](./screenshots/Screenshot_20251203_163510.png)

### Dialogue de Validation

![Dialogue de Validation](./screenshots/Screenshot_20251203_164443.png)

---

## 🛠️ Technologies Utilisées

### Langages & Frameworks

- **Java** : Langage principal
- **XML** : Design de l'interface
- **Android SDK** : Framework Android

### Bibliothèques

- **AndroidX** : Composants modernes
    - `androidx.appcompat`
    - `androidx.cardview`
    - `androidx.recyclerview`
- **Material Components** : Design Material
- **SharedPreferences** : Sauvegarde des données

### Outils de Développement

- **Android Studio** : IDE
- **Gradle** : Système de build
- **Git** : Contrôle de version

### Design Patterns Utilisés

1. **MVC (Model-View-Controller)**
    - Model : `Question.java`
    - View : Fichiers XML
    - Controller : Activities

2. **Singleton** : `ScoreManager`
3. **Factory** : `QuestionGenerator`
4. **Strategy** : Évaluation des expressions

---

## 👨‍💻 Auteur

**SYLLA N'faly**
- Email: 8n.sylla@gmail.com
- GitHub: [@8sylla](https://github.com/8sylla)
- LinkedIn: [8sylla](https://linkedin.com/in/8sylla)

---



