class SuperNumber{
	public static void main(String[] args) {
		int n = 1254;
		int oddDigitSum = 0;
		int evenDigitSum = 0;
		int r = 0;
		for(int t = n; t > 0; t /= 10){
			r = t % 10;
			if(r % 2 == 0) evenDigitSum += r;
			else oddDigitSum += r;
		}
		if(evenDigitSum == oddDigitSum){
			System.out.println(n+" is a Super Number");
		}else{
			System.out.println(n+" is not a Super Number");

		}
	}
}