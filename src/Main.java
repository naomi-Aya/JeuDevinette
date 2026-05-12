import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Générer un nombre aléatoire entre 1 et 100
        Random random = new Random();
        int randomNumber = random.nextInt(100) + 1;

        // Scanner pour lire l'entrée utilisateur
        Scanner scanner = new Scanner(System.in);

        int userGuess = 0;
        int attempts = 0;
        int maxAttempts = 10;

        System.out.println("=== Jeu de Devinettes ===");
        System.out.println("Devinez un nombre entre 1 et 100.");
        System.out.println("Vous avez 10 essais.");

        // Boucle du jeu
        while (attempts < maxAttempts) {

            System.out.print("Entrez votre nombre : ");
            userGuess = scanner.nextInt();

            attempts++;

            // Comparaison
            if (userGuess > randomNumber) {
                System.out.println("Le nombre est plus petit.");
            }
            else if (userGuess < randomNumber) {
                System.out.println("Le nombre est plus grand.");
            }
            else {
                System.out.println("Bravo ! Vous avez gagné !");
                System.out.println("Nombre d'essais : " + attempts);
                break;
            }

            // Nombre d'essais restants
            System.out.println("Essais restants : "
                    + (maxAttempts - attempts));
        }

        // Si l'utilisateur perd
        if (attempts == maxAttempts && randomNumber != userGuess) {
            System.out.println("Vous avez perdu !");
            System.out.println("Le bon nombre était : " + randomNumber);
        }

        scanner.close();
    }
}
