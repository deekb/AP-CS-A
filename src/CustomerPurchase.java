import java.util.Scanner;

public class CustomerPurchase {
    public static void main(String[] args) {

        // Constant for the value of a quarter
        final double QUARTER_VALUE = 0.25;

        // Create two variables
        // totalPrice: for the total price of purchased items
        // itemCount: for the total number of purchased items
        double totalPrice = 0;
        int itemCount = 0;

        // The customer is buying sunscreen for $7.26
        // Add this amount to the total and increment itemCount by 1
        totalPrice += 7.26;
        itemCount++;

        // The customer is buying a candle for $4.79
        // Add this amount to the total and increment itemCount by 1
        totalPrice += 4.79;
        itemCount++;

        // The customer is buying a flashlight for $12.99
        // Add this amount to the total and increment itemCount by 1
        totalPrice += 12.99;
        itemCount++;

        // The customer is buying chicken feed for 34.99 per bag
        // Ask the customer how many bags of chicken feed they would like
        // Add this to the total and update your itemCount

        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number of bags of chicken feed to purchase: ");
        int numBags= in.nextInt();

        totalPrice += numBags * 34.99;
        itemCount += numBags;

        // Print out the total and the number of items purchased so far
        System.out.println("The total price is: $" + totalPrice);
        System.out.println("The item count is: " + itemCount);

        // Add sales tax
        totalPrice *= 1.05;
        System.out.println("The total price with tax is: $" + totalPrice);

        // Given the payment listed below
        // calculate and display the change to be given back
        double payment = 200.0d;
        double change = payment - totalPrice;
        System.out.println("Your change is: $" + change);

        int numQuarters = (int)(change / QUARTER_VALUE);
        System.out.println("Change in all quarters is: " + numQuarters + " Quarters");
    }
}
