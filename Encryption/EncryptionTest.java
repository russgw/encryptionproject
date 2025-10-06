

import java.util.Scanner; 
public class EncryptionTest {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);

        Encryption enc = new Encryption();

        // Main program loop - keeps showing the menu until the user chooses to exit
        while (true) {
            System.out.println("Group Assignment 1");
            System.out.println("1) Encrypt a message");
            System.out.println("2) Decrypt a message");
            System.out.println("3) Exit");
            System.out.print("Enter choice (1-3): ");

            String input = sc.nextLine();

            if (input.length() != 1 || !(input.charAt(0) == '1' || input.charAt(0) == '2' || input.charAt(0) == '3')) {
                System.out.println("Error: Please enter valid input");
                continue; 
            }

            char choice = input.charAt(0);

            // Option 1: Encrypt a plaintext message
            if (choice == '1') {
                System.out.print("Enter plain-text message: ");
                String plain = sc.nextLine(); 
                String encrypted = enc.encrypt(plain); 
                System.out.println("Encrypted: " + encrypted); 

            // Option 2: Decrypt an encrypted message
            } else if (choice == '2') {
                System.out.print("Enter encrypted message: ");
                String encrypted = sc.nextLine(); 
                String decrypted = enc.decrypt(encrypted);
                System.out.println("Decrypted: " + decrypted); 

            // Option 3: Exit the program
            } else if (choice == '3') {
                System.out.println("Exiting.");
                sc.close(); 
                break; 
            }
        }
    }
}

