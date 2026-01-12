import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

public class SushiLabTest {

	private SushiLab lab;

	@BeforeEach
	public void setUp() {
		lab = new SushiLab();
	}

	@Test
	public void testQ1_PrintWelcomeMessage() {
		// Capture console output
		ByteArrayOutputStream outContent = new ByteArrayOutputStream();
		System.setOut(new PrintStream(outContent));

		lab.printWelcomeMessage();

		// Reset console
		System.setOut(System.out);

		// Normalize line endings and trim
		String output = outContent.toString().trim();
		assertEquals("Welcome to Java Sushi!", output);
	}

	@Test
	public void testQ2_CalculateTunaCost() {
		assertEquals(31.0, lab.calculateTunaCost(2), 0.01, "2 lbs at 15.50 should be 31.0");
		assertEquals(155.0, lab.calculateTunaCost(10), 0.01, "10 lbs at 15.50 should be 155.0");
	}

	@Test
	public void testQ3_TakeOrderName() {
		String input = "CaliforniaRoll";
		Scanner sc = new Scanner(new ByteArrayInputStream(input.getBytes()));
		assertEquals("CaliforniaRoll", lab.takeOrderName(sc));
	}

	@Test
	public void testQ4_ReadSpecialRequest() throws Exception {
		String input = "No wasabi please";
		BufferedReader br = new BufferedReader(new StringReader(input));
		assertEquals("No wasabi please", lab.readSpecialRequest(br));
	}

	@Test
	public void testQ5_FixPrinterError() {
		assertEquals(12.50, lab.fixPrinterError("12.50"), 0.01);
		assertEquals(5.00, lab.fixPrinterError("5"), 0.01);
	}

	@Test
	public void testQ6_CheckRiceStock() {
		assertEquals("Order Rice", lab.checkRiceStock(5));
		assertEquals("Order Rice", lab.checkRiceStock(9));
		assertEquals("Keep Cooking", lab.checkRiceStock(10));
		assertEquals("Keep Cooking", lab.checkRiceStock(50));
	}

	@Test
	public void testQ7_RateSpiciness() {
		assertEquals("Mild", lab.rateSpiciness(0));
		assertEquals("Medium", lab.rateSpiciness(1));
		assertEquals("Medium", lab.rateSpiciness(2));
		assertEquals("Spicy", lab.rateSpiciness(3));
		assertEquals("Spicy", lab.rateSpiciness(100));
	}

	@Test
	public void testQ8_PrepareSashimi() {
		assertEquals("Sashimi Sashimi Sashimi ", lab.prepareSashimi(3));
		assertEquals("Sashimi ", lab.prepareSashimi(1));
		assertEquals("", lab.prepareSashimi(0));
	}

	@Test
	public void testQ9_EatConveyerBeltSushi() {
		// Budget 10, Cost 3. Can eat 3 plates (9 cost), 1 left over.
		assertEquals(3, lab.eatConveyerBeltSushi(10.0, 3.0));

		// Budget 20, Cost 5. Can eat 4 plates exactly.
		assertEquals(4, lab.eatConveyerBeltSushi(20.0, 5.0));

		// Budget 2, Cost 5. Can eat 0 plates.
		assertEquals(0, lab.eatConveyerBeltSushi(2.0, 5.0));
	}

	@Test
	public void testQ10_CheckoutCustomer() {
		// Regular customer: 100 subtotal -> no discount -> 100 + 20% tip = 120
		assertEquals(120.0, lab.checkoutCustomer(100.0, false), 0.01);

		// VIP customer: 100 subtotal -> 85 discounted -> 85 + 20% tip (17) = 102
		assertEquals(102.0, lab.checkoutCustomer(100.0, true), 0.01);
	}
}