package exercice2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LecteurFichier {

    public void lireFichier(String chemin) throws IOException {

        try (BufferedReader lecteur =
                new BufferedReader(new FileReader(chemin))) {

            String ligne;

            while ((ligne = lecteur.readLine()) != null) {
                System.out.println(ligne);
            }
        }
    }
}