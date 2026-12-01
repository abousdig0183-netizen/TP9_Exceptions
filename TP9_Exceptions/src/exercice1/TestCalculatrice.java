package exercice1;

public class TestCalculatrice {

    public static void main(String[] args) {

        Calculatrice calc = new Calculatrice();

        // Tests des operations normales
        System.out.println("10 + 5 = " + calc.calculer(10, '+', 5));
        System.out.println("10 - 5 = " + calc.calculer(10, '-', 5));
        System.out.println("10 * 5 = " + calc.calculer(10, '*', 5));
        System.out.println("10 / 5 = " + calc.calculer(10, '/', 5));

        // Test division par zero
        try {
            System.out.println(calc.calculer(10, '/', 0));
        } catch (ArithmeticException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        // Test operateur invalide
        try {
            System.out.println(calc.calculer(10, '%', 5));
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}