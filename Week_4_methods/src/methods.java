import java.util.Scanner;

public class methods {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.println("First Line");
		newLine();
//		newLine();
//		newLine();
		System.out.println("Second Line");
		threeLine();
		System.out.println("Third Line");

		printTwice("Hello");

		printNTimes("Hello", 4);
		double root = Math.sqrt(17.0);
		System.out.printf("%.2f", root);

		System.out.println(Math.round(Math.toRadians(180.0)));

		String name = getName();
	}

	private static void printTwice(String string) {
		// TODO Auto-generated method stub
		System.out.println(string);
	}

	private static void newLine() {
		System.out.println();

	}

	private static void printNTimes(String word, int num) {
		for (int i = 0; i < num; i++) {
			System.out.print(word + " ");
		}
	}

	public static void threeLine() {
		{
			System.out.println();
			System.out.println();
			System.out.println();

			System.out.println("Enter your full name");
			String name = getName();
			System.out.println(name);

			// what is the radius
			// get input for radius
			// call for the diameter method sending radius
			// call the area method using radius
			// call the circumference method

		}
	}

	private static String getName() {
		// TODO Auto-generated method stub
		return null;
	}
}