class palindrome{
	public static void main(String[]args){
		int number=1551;
		int ref_number = number;
		int rem = 0;
		int reverse = 0;
		for (int i = 0; i<4; i++){
			rem = number%10;
			number = number/10;
			reverse = reverse*10 + rem;
		}
		if (reverse == ref_number){
			System.out.println("The number is a palindrome");
		}
		else {
			System.out.println("The number is not a palindrome");
                }
		
	}
}