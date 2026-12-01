package exercice3;

public class TestUser {

    public static void main(String[] args) {

        // Test 1 : Utilisateur valide
        try {
            User user1 = new User("Amina", 20);
            user1.afficherInformations();

        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("----------------");

        // Test 2 : Age invalide
        try {
            User user2 = new User("Sara", 16);
            user2.afficherInformations();

        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("----------------");

        // Test 3 : Nom vide
        try {
            User user3 = new User("", 22);
            user3.afficherInformations();

        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}