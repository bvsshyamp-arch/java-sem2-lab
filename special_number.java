class special_number{
	public static void main(String[]args){
		int number=1453;
		int rem = 0;
		int sum = 0;
		for (int i = 0; i<4; i++){
			rem = number%10;
			number = number/10;
			sum = sum+rem;
		}
		if (sum%2 == 0){
			System.out.println("The given number is a special number");
		}
		if (sum%2 != 0){
			System.out.println("The given number is not a special number");
		}
		System.out.println("Sum of the digits is: "+sum);
		
	}
}
