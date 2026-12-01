package exercice4;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class GestionnaireLogs {

    public void enregistrerErreur(Exception e) {

        try (PrintWriter writer =
                new PrintWriter(new FileWriter("erreurs.log", true))) {

            writer.println("Date : " + LocalDateTime.now());
            writer.println("Erreur : " + e.getMessage());
            writer.println("-----------------------------");

        } catch (IOException ex) {
            System.out.println("Impossible d'ecrire le fichier log.");
        }
    }
}