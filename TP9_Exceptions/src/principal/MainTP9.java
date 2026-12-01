package principal;

import exercice1.Calculatrice;
import exercice2.LecteurFichier;
import exercice3.User;
import exercice4.GestionnaireLogs;

import java.io.IOException;

public class MainTP9 {

    public static void main(String[] args) {

        GestionnaireLogs logs = new GestionnaireLogs();

        System.out.println("===== EXERCICE 1 : CALCULATRICE =====");

        Calculatrice calc = new Calculatrice();

        try {
            System.out.println("10 + 5 = " +
                    calc.calculer(10, '+', 5));

            System.out.println("10 / 0 = " +
                    calc.calculer(10, '/', 0));

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
            logs.enregistrerErreur(e);
        }

        System.out.println("\n===== EXERCICE 2 : LECTURE FICHIER =====");

        LecteurFichier lecteur = new LecteurFichier();

        try {
            lecteur.lireFichier("test.txt");

        } catch (IOException e) {
            System.out.println("Erreur lecture : " + e.getMessage());
            logs.enregistrerErreur(e);
        }

        System.out.println("\n===== EXERCICE 3 : VALIDATION USER =====");

        try {
            User user = new User("Amina", 20);
            user.afficherInformations();

            User user2 = new User("Sara", 16);
            user2.afficherInformations();

        } catch (IllegalArgumentException e) {
            System.out.println("Erreur validation : " + e.getMessage());
            logs.enregistrerErreur(e);
        }

        System.out.println("\n===== FIN DU PROGRAMME =====");
    }
}