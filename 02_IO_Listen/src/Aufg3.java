import java.util.ArrayList;
import java.util.Scanner;

public class Aufg3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> playerNames = new ArrayList<>();

        String name = "";
        while (true) {
            System.out.println("Spielernamen eingeben (Eingabe: beenden)");
            name = sc.nextLine();

            if (name.length() == 0) {
                break;
            }
            playerNames.add(name);
        }
        System.out.println("Alle Spieler: " + playerNames);
        sc.close();
    }
}