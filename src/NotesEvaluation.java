import java.util.Scanner;

public class NotesEvaluation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez votre note (0-20) : ");
        double note = scanner.nextDouble();

        if (note >= 16 && note <= 20) {
            System.out.println("Très bien");
        } else if (note >= 12) {
            System.out.println("Bien");
        } else if (note >= 10) {
            System.out.println("Assez bien");
        } else if (note >= 0) {
            System.out.println("Insuffisant");
        } else {
            System.out.println("Note invalide");
        }

        scanner.close();
    }
}
