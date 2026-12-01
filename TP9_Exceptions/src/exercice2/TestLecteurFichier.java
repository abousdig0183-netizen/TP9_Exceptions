package exercice2;

import java.io.IOException;

public class TestLecteurFichier {

    public static void main(String[] args) {

        LecteurFichier lecteur = new LecteurFichier();

        try {
            lecteur.lireFichier("test.txt");

        } catch (IOException e) {
            System.out.println("Erreur de lecture : " + e.getMessage());
        }
    }
}