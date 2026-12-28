class reverse_number{
	public static void main(String[]args){
		int number=1453;
		int rem = 0;
		int reverse = 0;
		for (int i = 0; i<4; i++){
			rem = number%10;
			number = number/10;
			reverse = reverse*10 + rem;
		}
		
		System.out.println("Reversed number is: "+reverse);
		
	}
}