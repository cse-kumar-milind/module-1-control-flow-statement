class AutobiographicalNumber{
	public static void main(String[] args) {
		int n = 2020;
		int digitSum = 0;
		int digitCount = 0;
		for(int t = n; t > 0; t /= 10){
			digitSum += t % 10;
			digitCount++;
		}
		if(digitSum == digitCount){
			System.out.println(n+" is a Autobiographical Number");
		}else{
			System.out.println(n+" is not a Autobiographical Number");

		}
	}
}