

import java.util.ArrayList;

/// Group Assignment 1
/// Part 1 & Part 2 - Encryption Class Setup, Basic Methods, and Encryption/Decryption Logic
public class Encryption {

    ArrayList<Character> symbols = new ArrayList<Character>();
    ArrayList<Character> alphabets = new ArrayList<Character>();

    public Encryption() {

        symbols.add('!');
        symbols.add('@');
        symbols.add('#');
        symbols.add('$');
        symbols.add('^');
        symbols.add('&');
        symbols.add('*');
        symbols.add('(');
        symbols.add(')');
        symbols.add('_');
        symbols.add('-');
        symbols.add('+');
        symbols.add('=');
        symbols.add('?');
        symbols.add(',');
        symbols.add('{');
        symbols.add('}');
        symbols.add('[');
        symbols.add(']');
        symbols.add('/');
        symbols.add('|');
        symbols.add(';');
        symbols.add(':');
        symbols.add('.');
        symbols.add('<');
        symbols.add('>');

        for (char letter = 'a'; letter <= 'z'; letter++) {
            alphabets.add(letter);
        }
    }

    /**
     * Method 1: Returns the alphabet at a given index.
     * Example: index 0 -> 'a'
     */
    public char returnAlphabet(int index) {
        if (index >= 0 && index < alphabets.size()) {
            return alphabets.get(index);
        } else {
            return '?'; // invalid index
        }
    }

    /**
     * Method 2: Returns the index of a given alphabet.
     * Example: 'a' -> 0, 'z' -> 25
     */
    public int returnAlphabetIndex(char letter) {
        return alphabets.indexOf(letter);
    }

    /**
     * Method 3: Returns the symbol at a given index.
     * Example: index 5 -> '&'
     */
    public char returnSymbol(int index) {
        if (index >= 0 && index < symbols.size()) {
            return symbols.get(index);
        } else {
            return '?'; // invalid index
        }
    }

    /**
     * Method 4: Returns the index of a given symbol.
     * Example: '!' -> 0, ':' -> 22
     */
    public int returnSymbolIndex(char symbol) {
        return symbols.indexOf(symbol);
    }

    /**
     * Method 5: Encrypts a plain-text string into symbols.
     * Converts text to lowercase and replaces letters with corresponding symbols.
     * Returns an error message if any non-alphabetic character is found.
     */
    public String encrypt(String plain) {
        if (plain == null) return "Error: Invalid Character";

        String lower = plain.toLowerCase();
        StringBuilder encrypted = new StringBuilder();

        for (char c : lower.toCharArray()) {
            int index = returnAlphabetIndex(c);
            if (index == -1) {
                return "Error: Invalid Character";
            }
            encrypted.append(returnSymbol(index));
        }
        return encrypted.toString();
    }

    /**
     * Method 6: Decrypts an encrypted string back into plain text.
     * Replaces symbols with their corresponding alphabetic letters.
     * Returns an error message if any invalid symbol is found.
     */
    public String decrypt(String cipher) {
        if (cipher == null) return "Error: Invalid Symbol";

        StringBuilder decrypted = new StringBuilder();

        for (char s : cipher.toCharArray()) {
            int index = returnSymbolIndex(s);
            if (index == -1) {
                return "Error: Invalid Symbol";
            }
            decrypted.append(returnAlphabet(index));
        }
        return decrypted.toString();
    }
}
