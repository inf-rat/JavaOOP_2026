import java.util.Scanner;

public class Aufg2ab {
    public static void main(String[] args) {
        Scanner keyboardinput = new Scanner(System.in);

        System.out.println("Hallo, wer bist du denn?");
        String userName = keyboardinput.nextLine();

        if (userName.isEmpty()) {
            System.out.println("Fehler: Du hast keinen Namen eingegeben.");
        } else {
            System.out.println("Willkommen, " + userName + "!");
        }

        keyboardinput.close();
    }
}