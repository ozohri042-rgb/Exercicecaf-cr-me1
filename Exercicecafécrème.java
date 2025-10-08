import java.util.Scanner;

public class Exercicecafécrème {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println(
                "Bonjour ! Je suis l'assistant de la machine à café. Dites-moi les pièces jaunes dont vous disposez");

        // déclaration des variables

        int cafeCreme = 100;
        System.out.println("combien on a de pièces jaune de 1 centime?");
        int centime1 = sc.nextInt();
        System.out.println("combien on a de pièces jaune de 5 centime?");
        int centime5 = sc.nextInt();
        System.out.println("combien on a de pièces jaune de 10 centime?");
        int centime10 = sc.nextInt();
        System.out.println("combien on a de pièces jaune de 20 centime?");
        int centime20 = sc.nextInt();
        System.out.println("combien on a de pièces jaune de 50 centime?");
        int centime50 = sc.nextInt();

        // on calcule le total des pièces

        int total = centime1 * 1 + centime5 * 5 + centime10 * 10 + centime20 * 20 + centime50 * 50;
        // On compare avec le prix du cafe
        if (cafeCreme > total) {
            System.out.println("Il vous manque" + (cafeCreme - total) + "cents pour prendre un cafe.");
        } else if (cafeCreme < total) {
            System.out.println("Il vous reste" + (total - cafeCreme) + "apres avoir pris votre cafe.");
        } else if (total == cafeCreme)
            System.out.println("Vous avez exactement de quoi vous payer le cafe !");
    }
}
