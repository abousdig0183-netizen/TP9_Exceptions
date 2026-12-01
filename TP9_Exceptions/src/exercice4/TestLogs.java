package exercice4;

public class TestLogs {

    public static void main(String[] args) {

        GestionnaireLogs gestionnaire = new GestionnaireLogs();

        try {
            int resultat = 10 / 0;

        } catch (ArithmeticException e) {

            System.out.println("Une erreur est detectee.");

            gestionnaire.enregistrerErreur(e);

            System.out.println("Erreur enregistree dans le fichier.");
        }
    }
}