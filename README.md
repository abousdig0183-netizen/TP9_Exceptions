# TP 9 : Exceptions en Java

## 1. Présentation

Ce TP a pour objectif de comprendre et de maîtriser la gestion des exceptions en Java, ainsi que la lecture de fichiers, la validation des données et la journalisation des erreurs.

## 2. Objectifs pédagogiques

- Comprendre le mécanisme des exceptions en Java.
- Utiliser `try`, `catch` et `finally`.
- Comprendre la différence entre `throw` et `throws`.
- Créer et gérer des exceptions.
- Lire des fichiers avec les classes Java.
- Utiliser le mécanisme Try-With-Resources.
- Valider les données d'un utilisateur.
- Enregistrer les erreurs dans un fichier log.

## 3. Structure du projet

```text
TP9_Exceptions/
│
├── src/
│   ├── exercice1/
│   │   ├── Calculatrice.java
│   │   └── TestCalculatrice.java
│   │
│   ├── exercice2/
│   │   ├── LecteurFichier.java
│   │   └── TestLecteurFichier.java
│   │
│   ├── exercice3/
│   │   ├── User.java
│   │   └── TestUser.java
│   │
│   ├── exercice4/
│   │   ├── GestionnaireLogs.java
│   │   └── TestLogs.java
│   │
│   └── principal/
│       └── MainTP9.java
│
├── test.txt
├── erreurs.log
└── README.md
```

## 4. Description des exercices

### Exercice 1 : Calculatrice sécurisée
- Réalisation d'une calculatrice avec les opérations de base.
- Gestion de la division par zéro avec `ArithmeticException`.
- Gestion des opérateurs invalides avec `IllegalArgumentException`.

### Exercice 2 : Lecture de fichiers
- Lecture d'un fichier texte avec `BufferedReader`.
- Propagation des exceptions avec `throws IOException`.
- Fermeture des ressources avec `finally`.
- Modernisation du code avec Try-With-Resources.

### Exercice 3 : Validation métier dans la classe User
- Création d'une classe `User`.
- Validation du nom et de l'âge.
- Utilisation de `IllegalArgumentException` pour les données invalides.

### Exercice 4 : Journalisation des erreurs
- Création de la classe `GestionnaireLogs`.
- Enregistrement des erreurs dans le fichier `erreurs.log`.
- Utilisation de `FileWriter` et `PrintWriter`.
- Ajout de la date et de l'heure avec `LocalDateTime`.

### Intégration finale
Création de la classe `MainTP9` pour regrouper les différents exercices dans un seul programme principal.

## 5. Concepts Java utilisés

| Concept | Description |
|---|---|
| `try` | Bloc contenant le code susceptible de provoquer une exception |
| `catch` | Capture et traitement d'une exception |
| `finally` | Bloc exécuté après le traitement |
| `throw` | Déclenchement d'une exception |
| `throws` | Déclaration de propagation d'une exception |
| Try-With-Resources | Fermeture automatique des ressources |
| `IOException` | Exception liée aux opérations d'entrée/sortie |
| `ArithmeticException` | Exception liée aux opérations arithmétiques |
| `IllegalArgumentException` | Exception liée à un argument invalide |

## 6. Exécution du projet

1. Ouvrir le projet `TP9_Exceptions` dans Eclipse.
2. Vérifier que le fichier `test.txt` existe à la racine du projet.
3. Exécuter les classes de test individuellement.
4. Exécuter `principal.MainTP9` pour lancer le programme complet.
5. Vérifier le fichier `erreurs.log` pour consulter les erreurs enregistrées.

## 7. Résultat attendu

Le programme permet de :
- Effectuer des calculs sécurisés.
- Lire le contenu d'un fichier texte.
- Vérifier les informations d'un utilisateur.
- Détecter et traiter les exceptions.
- Enregistrer les erreurs dans un fichier log.

## 8. Environnement de développement

- Langage : Java
- IDE : Eclipse
- Gestion des fichiers : Java I/O
- Version Java : compatible avec les fonctionnalités utilisées dans le projet

## 9. Conclusion

Ce TP permet de maîtriser les mécanismes fondamentaux de gestion des exceptions en Java et de développer des applications plus robustes, fiables et faciles à maintenir.
