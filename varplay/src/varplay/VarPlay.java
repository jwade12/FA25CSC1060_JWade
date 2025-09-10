package varplay;

public class VarPlay {

	public static void main(String[] args) {
		int a;
		int b; //declaring ints
		a = 1;
		b = a + 1; //initializing ints;
		//32 bits
		int c = a + b;
		float f = 1.1f;
		double d = 2.2;
		System.out.println(f * 10);
		System.out.println(f + f + f + f + f + f + f + f + f + f);
		
		char ch = 'a';
		
		String word = "2";// String literal
		
		System.out.println(Integer.parseInt(word) + 2 + " That's pretty neat");
		
		System.out.println(word + " " + word);
		
		boolean bool = true;
		
		System.out.println("" + bool + !bool);
		
		if (bool) System.out.println("We're good");
		
		System.out.println(word + " has " + word.length() + " letters");
		
		System.out.println(d + a);
		
		if (c % 2 == 0)System.out.println("c is an even number");
			
			
			
		}
		
		// TODO Auto-generated method stub

	}

