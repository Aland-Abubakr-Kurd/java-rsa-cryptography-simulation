// Author: Aland Abubakr
// GitHub: https://github.com/Aland-Abubakr-Kurd

import java.util.Scanner;

// ClassicalRSA demonstrates the fundamental mathematics behind RSA public-key cryptography.
// It shows key generation, encryption, decryption, and a basic factorization attack.

public class ClassicalRSA {

    static Scanner scanner = new Scanner(System.in);

    // Command line text colors
    final static String RED = "\u001b[31;1m";
    final static String BLUE = "\u001b[36;1m";
    final static String GREEN = "\u001b[32;1m";
    final static String YELLOW = "\u001b[33;1m";
    final static String RESET = "\u001b[0m";

    // Core RSA operation: computes (base^exponent) % modulus
    // Doing the modulo operation inside the loop prevents integer overflow!
    static int encrypt(int message, int keyExponent, int modulus) {
        int result = 1;
        for (int i = 0; i < keyExponent; i++) {
            result = (result * message) % modulus;
        }
        return result;
    }

    // Decryption uses the exact same mathematical operation as encryption, just with the private key!
    static int decrypt(int encryptedMessage, int keyExponent, int modulus) {
        int result = 1;
        for (int i = 0; i < keyExponent; i++) {
            result = (result * encryptedMessage) % modulus;
        }
        return result;
    }

    // Simulates an attacker trying to break the public key by finding its prime factors
    static void breakPublicKey(int publicModulus) {
        for (int i = 2; i <= Math.sqrt(publicModulus); i++) {
            if (publicModulus % i == 0) {
                System.out.println(RED + "✗ Attacker successfully factored the modulus!" + RESET);
                System.out.println(RED + "  Found factors: " + i + " × " + (publicModulus / i) + " = " + publicModulus + RESET);
                System.out.println(RED + "  The attacker can now compute the private key and decrypt messages." + RESET);
                return;
            }
        }
        System.out.println(GREEN + "✓ Attacker failed to break the public key." + RESET);
    }

    // Utility method to pause the program so the user can read the output
    static void waitForUser() {
        System.out.print(YELLOW + "\nEnter 'c' to continue or 'q' to quit: " + RESET);
        while (true) {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("c")) return;
            if (input.equalsIgnoreCase("q")) {
                System.out.println(GREEN + "Program terminated. Have a great day! :D" + RESET);
                System.exit(0);
            }
            System.out.print(RED + "*) Invalid input. Please enter 'c' or 'q': " + RESET);
        }
    }

    public static void main(String[] args) {

        System.out.println(BLUE + "\n=== RSA Communication Demo (Conceptual) ===" + RESET);

        // ======================
        // Phase 1: Key Setup
        // ======================
        System.out.println(BLUE + "\n=== Phase 1: Key Generation ===" + RESET);

        // Pre-computed tiny RSA keys for demonstration
        int alicePublicModulus = 77;
        int alicePublicKey = 7;
        int alicePrivateKey = 43;

        int bobPublicModulus = 221;
        int bobPublicKey = 5;
        int bobPrivateKey = 77;

        System.out.println("\nAlice generates her RSA key pair:");
        System.out.println("  Public Key:  (e=" + alicePublicKey + ", n=" + alicePublicModulus + ")");
        System.out.println("  Private Key: (d=" + alicePrivateKey + ", n=" + alicePublicModulus + ")");
        System.out.println(GREEN + "  → Alice publishes her public key" + RESET);

        waitForUser();

        System.out.println("\nBob generates his RSA key pair:");
        System.out.println("  Public Key:  (e=" + bobPublicKey + ", n=" + bobPublicModulus + ")");
        System.out.println("  Private Key: (d=" + bobPrivateKey + ", n=" + bobPublicModulus + ")");
        System.out.println(GREEN + "  → Bob publishes his public key" + RESET);

        waitForUser();

        // ======================
        // Phase 2: Choose sender
        // ======================
        int choice = 0;

        // Loop with try-catch to prevent crashes on bad user input
        while (true) {
            System.out.println(BLUE + "\n=== Phase 2: Message Exchange ===" + RESET);
            System.out.println("- Who is sending the message?");
            System.out.println("  1 - Alice → Bob");
            System.out.println("  2 - Bob → Alice");
            System.out.print("> ");

            try {
                // Using Integer.parseInt with nextLine() prevents buffer leftover bugs
                choice = Integer.parseInt(scanner.nextLine());
                if (choice == 1 || choice == 2) {
                    break; // Valid input, exit loop
                } else {
                    System.out.println(RED + "*) Invalid option! Please enter 1 or 2." + RESET);
                }
            } catch (NumberFormatException e) {
                System.out.println(RED + "*) Invalid input! Please enter a valid number." + RESET);
            }
        }

        int message = 9;
        int encrypted;
        int decrypted;

        String sender = (choice == 1) ? "Alice" : "Bob";
        String receiver = (choice == 1) ? "Bob" : "Alice";

        System.out.println(GREEN + "\n" + sender + " wants to send a message to " + receiver + RESET);
        System.out.println("Original message: " + message);

        waitForUser();

        // ======================
        // Phase 3: Encryption
        // ======================
        System.out.println(BLUE + "\n=== Phase 3: Encryption ===" + RESET);

        if (choice == 1) {
            System.out.println("Alice encrypts the message using Bob's PUBLIC key");
            System.out.println("  Message (m): " + message);
            System.out.println("  Bob's public key: (e=" + bobPublicKey + ", n=" + bobPublicModulus + ")");
            System.out.println("  Formula: c = m^e mod n");
            System.out.println("  Computing: " + message + "^" + bobPublicKey + " mod " + bobPublicModulus);

            encrypted = encrypt(message, bobPublicKey, bobPublicModulus);

            System.out.println(GREEN + "\n  Encrypted message (c): " + encrypted + RESET);
            System.out.println(GREEN + "  → Alice sends " + encrypted + " to Bob over a public channel" + RESET);
        } else {
            System.out.println("Bob encrypts the message using Alice's PUBLIC key");
            System.out.println("  Message (m): " + message);
            System.out.println("  Alice's public key: (e=" + alicePublicKey + ", n=" + alicePublicModulus + ")");
            System.out.println("  Formula: c = m^e mod n");
            System.out.println("  Computing: " + message + "^" + alicePublicKey + " mod " + alicePublicModulus);

            encrypted = encrypt(message, alicePublicKey, alicePublicModulus);

            System.out.println(GREEN + "\n  Encrypted message (c): " + encrypted + RESET);
            System.out.println(GREEN + "  → Bob sends " + encrypted + " to Alice over a public channel" + RESET);
        }

        waitForUser();

        // ======================
        // Phase 4: Decryption
        // ======================
        System.out.println(BLUE + "\n=== Phase 4: Decryption ===" + RESET);

        if (choice == 1) {
            System.out.println("Bob receives the encrypted message: " + encrypted);
            System.out.println("Bob decrypts using his PRIVATE key");
            System.out.println("  Encrypted message (c): " + encrypted);
            System.out.println("  Bob's private key: (d=" + bobPrivateKey + ", n=" + bobPublicModulus + ")");
            System.out.println("  Formula: m = c^d mod n");
            System.out.println("  Computing: " + encrypted + "^" + bobPrivateKey + " mod " + bobPublicModulus);

            decrypted = decrypt(encrypted, bobPrivateKey, bobPublicModulus);

            System.out.println(GREEN + "\n  Decrypted message (m): " + decrypted + RESET);
            System.out.println(GREEN + "  ✓ Bob successfully recovered the original message!" + RESET);
        } else {
            System.out.println("Alice receives the encrypted message: " + encrypted);
            System.out.println("Alice decrypts using her PRIVATE key");
            System.out.println("  Encrypted message (c): " + encrypted);
            System.out.println("  Alice's private key: (d=" + alicePrivateKey + ", n=" + alicePublicModulus + ")");
            System.out.println("  Formula: m = c^d mod n");
            System.out.println("  Computing: " + encrypted + "^" + alicePrivateKey + " mod " + alicePublicModulus);

            decrypted = decrypt(encrypted, alicePrivateKey, alicePublicModulus);

            System.out.println(GREEN + "\n  Decrypted message (m): " + decrypted + RESET);
            System.out.println(GREEN + "  ✓ Alice successfully recovered the original message!" + RESET);
        }

        waitForUser();

        // ======================
        // Phase 5: Security Test
        // ======================
        System.out.println(BLUE + "\n=== Phase 5: Security Analysis ===" + RESET);

        if (choice == 1) {
            System.out.println("An attacker intercepts the encrypted message: " + encrypted);
            System.out.println("The attacker also knows Bob's public key: (e=" + bobPublicKey + ", n=" + bobPublicModulus + ")");
            System.out.println("\nThe attacker attempts to factor the modulus n=" + bobPublicModulus + "...\n");
            breakPublicKey(bobPublicModulus);
        } else {
            System.out.println("An attacker intercepts the encrypted message: " + encrypted);
            System.out.println("The attacker also knows Alice's public key: (e=" + alicePublicKey + ", n=" + alicePublicModulus + ")");
            System.out.println("\nThe attacker attempts to factor the modulus n=" + alicePublicModulus + "...\n");
            breakPublicKey(alicePublicModulus);
        }

        waitForUser();

        System.out.println(YELLOW + "\n=== Security Note ===" + RESET);
        System.out.println("⚠ These small keys (77, 221) are trivially breakable");
        System.out.println("✓ Real RSA uses 2048+ bit keys (617 digits!)");
        System.out.println("✓ Factoring such large numbers is computationally infeasible");

        System.out.println(BLUE + "\n=== End of RSA Demo ===" + RESET);
    }
}