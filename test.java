public class test{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        employe employeMax = null;
        double maxSalaire = 0;
        char continuer;

        do {
            System.out.println("\n=== Saisie des informations d'un employé ===");

            System.out.print("Nom : ");
            String nom = scanner.next();

            System.out.print("Prénom : ");
            String prenom = scanner.next();

            System.out.print("Âge : ");
            int age = scanner.nextInt();

            System.out.print("Salaire : ");
            double salaire = scanner.nextDouble();

            employe emp = new employe(nom, prenom, age, salaire);

            // Vérifier si c’est le salaire le plus grand
            if (salaire > maxSalaire) {
                maxSalaire = salaire;
                employeMax = emp;
            }

            System.out.print("Voulez-vous ajouter un autre employé ? (o/n) : ");
            continuer = scanner.next().charAt(0);

        } while (continuer == 'o' || continuer == 'O');

        // Affichage du résultat
        System.out.println("\n=== Salaire le plus grand ===");
        if (employeMax != null) {
            employeMax.afficherInfos();
        } else {
            System.out.println("Aucun employé saisi.");
        }

        scanner.close();
    }{
}
