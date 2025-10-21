package PinChecker;

import java.util.Scanner;

public class PinChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correctPin = "1234"; // nümunə PIN
        int attempts = 0;
        int maxAttempts = 3;

        while (attempts < maxAttempts) {
            System.out.print("PIN daxil et: ");
            String input = sc.nextLine().trim();
            attempts++;

            if (input.equals(correctPin)) {
                System.out.println("PIN doğrudur. Xoş gəlmisiniz.");
                return;
            } else {
                System.out.println("Yanlış PIN. Qalan cəhd: " + (maxAttempts - attempts));
            }
        }

        System.out.println("3 dəfə yanlış daxil etdiniz. Kart bloklandı.");
    }
}
