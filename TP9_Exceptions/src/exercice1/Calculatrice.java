
package exercice1;

public class Calculatrice {

    public double calculer(double a, char operation, double b) {

        switch (operation) {

            case '+':
                return a + b;

            case '-':
                return a - b;

            case '*':
                return a * b;

            case '/':
                if (b == 0) {
                    throw new ArithmeticException(
                        "Division par zero impossible."
                    );
                }
                return a / b;

            default:
                throw new IllegalArgumentException(
                    "Operateur invalide."
                );
        }
    }
}
