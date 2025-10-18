public class employe import java.util.Scanner;

public class employe{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nom, prenom;
        int age;
        double salaire, maxSalaire = 0;
        char continuer;

        do {
            System.out.println("=== Saisie des informations d'un employé ===");

            System.out.print("Nom : ");
            nom = scanner.next();

            System.out.print("Prénom : ");
            prenom = scanner.next();

            System.out.print("Âge : ");
            age = scanner.nextInt();

            System.out.print("Salaire : ");
            salaire = scanner.nextDouble();

            if (salaire > maxSalaire) {
                maxSalaire = salaire;
            }

            System.out.print("Voulez-vous ajouter un autre employé ? (o/n) : ");
            continuer = scanner.next().charAt(0);

        } while (continuer == 'o' || continuer == 'O');

        System.out.println("\nLe salaire le plus grand est : " + maxSalaire + " €");

        scanner.close();
    }
}
{
}
