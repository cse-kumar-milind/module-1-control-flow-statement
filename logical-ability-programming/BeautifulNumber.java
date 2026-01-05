class BeautifulNumber{
	public static void main(String[] args) {
		int n = 1235;
		int oddDigitCount = 0;
		int evenDigitCount = 0;
		int r = 0;
		for(int t = n; t > 0; t /= 10){
			r = t % 10;
			if(r % 2 == 0) evenDigitCount++;
			else oddDigitCount++;
		}
		if(evenDigitCount == oddDigitCount){
			System.out.println(n+" is a Beautiful Number");
		}else{
			System.out.println(n+" is not a Beautiful Number");

		}
	}
}