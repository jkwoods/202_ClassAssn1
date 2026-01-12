import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class SushiLab {

	// ---------------------------------------------------------
	// QUESTION 1: System.out.print
	// ---------------------------------------------------------
	// The restaurant is opening!
	// Write a statement that prints exactly: "Welcome to Java Sushi!"
	// followed by a new line.
	public void printWelcomeMessage() {
		// TODO: Write your code here
	}

	// ---------------------------------------------------------
	// QUESTION 2: Variables & Math
	// ---------------------------------------------------------
	// We need to calculate the cost of the raw ingredients.
	// 1. Create a double variable named 'tunaPrice' and set it to 15.50.
	// 2. Create an int variable named 'lbs' and set it to the 'amount' parameter.
	// 3. Return the total cost (price * amount).
	public double calculateTunaCost(int amount) {
		// TODO: Write your code here
		return 0.0; // placeholder
	}

	// ---------------------------------------------------------
	// QUESTION 3: Scanner (Input)
	// ---------------------------------------------------------
	// A customer is placing an order.
	// Use the provided Scanner object to read the next String (the order name).
	// Return that String.
	// Parameter: scan -> A Scanner object connected to input
	// Return: The string entered by the user
	public String takeOrderName(Scanner scan) {
		// TODO: Write your code here
		return ""; // placeholder
	}

	// ---------------------------------------------------------
	// QUESTION 4: BufferedReader (Input)
	// ---------------------------------------------------------
	// Sometimes we use the legacy ordering system (BufferedReader).
	// Read a single line of text from the provided BufferedReader.
	// Return that line.
	// Parameter: br -> A BufferedReader object
	// Return: The line read
	public String readSpecialRequest(BufferedReader br) throws IOException {
		// TODO: Write your code here
		return ""; // placeholder
	}

	// ---------------------------------------------------------
	// QUESTION 5: Type Casting (String to Number)
	// ---------------------------------------------------------
	// The receipt printer messed up and printed the price as a String!
	// 1. Convert the String parameter 'priceTag' into a double.
	// 2. Return that double.
	// (Assume the string is a valid number like "12.50")
	public double fixPrinterError(String priceTag) {
		// TODO: Write your code here
		return 0.0; // placeholder
	}

	// ---------------------------------------------------------
	// QUESTION 6: Conditional Statements (Basic)
	// ---------------------------------------------------------
	// Check if we have enough rice.
	// If 'riceKg' is less than 10, return "Order Rice".
	// Otherwise, return "Keep Cooking".
	public String checkRiceStock(int riceKg) {
		// TODO: Write your code here
		return ""; // placeholder
	}

	// ---------------------------------------------------------
	// QUESTION 7: Conditional Statements (Complex)
	// ---------------------------------------------------------
	// Determine the spicy level of a roll based on the number of chili peppers.
	// - 0 peppers: return "Mild"
	// - 1 to 2 peppers: return "Medium"
	// - 3 or more peppers: return "Spicy"
	public String rateSpiciness(int chiliPeppers) {
		// TODO: Write your code here
		return ""; // placeholder
	}

	// ---------------------------------------------------------
	// QUESTION 8: Loops (For Loop)
	// ---------------------------------------------------------
	// The Chef needs to prepare 'n' pieces of Sashimi.
	// Use a FOR loop to build a String.
	// For every piece, append "Sashimi " (with a space) to a result string.
	// Example: if n=3, return "Sashimi Sashimi Sashimi "
	public String prepareSashimi(int n) {
		String result = "";
		// TODO: Write your for-loop here

		return result;
	}

	// ---------------------------------------------------------
	// QUESTION 9: Loops (While Loop)
	// ---------------------------------------------------------
	// A customer is eating at the conveyer belt.
	// Start with `moneySpent` at 0.
	// While `moneySpent` is strictly less than `budget`:
	// 1. Add `plateCost` to `moneySpent`.
	// 2. Increment a counter for plates eaten.
	// Return the total number of plates eaten.
	// (Note: Assume they buy until they can't afford the NEXT one).
	public int eatConveyerBeltSushi(double budget, double plateCost) {
		int plates = 0;
		double moneySpent = 0;

		// TODO: Write your while-loop here
		// Hint: Check if (moneySpent + plateCost <= budget) inside or as the condition

		return plates;
	}

	// ---------------------------------------------------------
	// QUESTION 10: Putting it all together
	// ---------------------------------------------------------
	// Calculate the final bill.
	// 1. If 'isVIP' is true, give a 15% discount (multiply subtotal by 0.85).
	// 2. Otherwise, no discount.
	// 3. Finally, add a 20% tip to the (possibly discounted) amount.
	// Return the final dollar amount.
	public double checkoutCustomer(double subtotal, boolean isVIP) {
		// TODO: Write your code here
		return 0.0; // placeholder
	}
}