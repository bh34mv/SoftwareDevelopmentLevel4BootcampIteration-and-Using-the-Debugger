class Main {
	public static void main(String[] args) {
		
		// Set initial numbers and print them.
		int num1 = 1;
		int num2 = 2;
		System.out.println(num1);
		System.out.println(num2);
		
		// Set length of generated sequence.
		int sequenceLength = 10;
		
		for (int i=0; i < sequenceLength; i++) {
			// Work out next number in sequence and print it.
			int sum = num1 + num2;
			System.out.println(sum);
		}
	}
}