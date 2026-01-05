class SpyNumber{
	public static void main(String[] args) {
		int n = 1234;
		int digitSum = 0;
		int digitProduct = 1;
		int r = 0;
		for(int t = n; t > 0; t /= 10){
			r = t % 10;
			digitSum += r;
			digitProduct *= r;
		}
		if(digitSum == digitProduct){
			System.out.println(n+" is a Spy Number");
		}else{
			System.out.println(n+" is not a Spy Number");

		}
	}
}