class NumberVerifierSystem{
	public static void main(String[] args) {
		int n = -5;

		if((n < 0) && (n % 2 == 0)){
			System.out.println(n+" is a Negative and Even Number");
		}
		if((n < 0) && (n % 2 != 0)){
			System.out.println(n+" is a Negative and Odd Number");
		}
		if((n == 0) && (n % 2 == 0) && (n / 2 == 0)){
			System.out.println(n+" is a Neutral Number");
		}
		if((n > 0) && (n % 2 == 0)){
			System.out.println(n+" is a Positive and Even Number");
		}
		if((n > 0) && (n % 2 != 0)){
			System.out.println(n+" is a Positive and Odd Number");
		}
	}
}