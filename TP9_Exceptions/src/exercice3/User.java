package exercice3;

public class User {

    private String nom;
    private int age;

    public User(String nom, int age) {

        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Le nom ne peut pas etre vide."
            );
        }

        if (age < 18) {
            throw new IllegalArgumentException(
                "L'utilisateur doit avoir au moins 18 ans."
            );
        }

        this.nom = nom;
        this.age = age;
    }

    public void afficherInformations() {
        System.out.println("Nom : " + nom);
        System.out.println("Age : " + age);
    }
}