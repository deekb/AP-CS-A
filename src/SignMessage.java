import java.util.Random;

public class SignMessage {
    public static void main(String[] args) {
        // Create and instantiate a String Object called message
        String message = "Welcome to Bit's and Byte's General Store!";

        // Print the message
        System.out.println(message);

        // Update message with Today's special
        message = "Today's special is PIRATES! All PIRATES are 50% off!";

        // Print the message
        System.out.println(message);

        // Fix the message by replacing "PIRATES" with "PLATES"
        String oldWord = "PIRATES";
        String newWord = "PLATES";

        int startOfOldWord = message.indexOf(oldWord);
        message = message.substring(0, startOfOldWord) + newWord + message.substring(startOfOldWord + oldWord.length());
        startOfOldWord = message.indexOf(oldWord);
        message = message.substring(0, startOfOldWord) + newWord + message.substring(startOfOldWord + oldWord.length());

        // Print updated message
        System.out.println(message);

        // Make the sale percentage random
        int percentOff = (int)(Math.random() * (60 - 20 + 1)) + 20;

        message = message.substring(0, message.indexOf("50")) + percentOff + message.substring(message.indexOf("50") + 2);
        // Print the message with the new percentage off
        System.out.println(message);

        System.out.println(11 / 2.0);
        System.out.println(11 / (double)2);
    }
}
