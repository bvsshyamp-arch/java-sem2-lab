class sum_even{
public static void main (String[] args){
int number=67;
int sum=0;
for (int i=1;i<=number;i++){
	if (i%2==0){
		sum = sum+i;
	}
}
System.out.print("Sum of even numbers bw 1 and the given number is "+sum);

}
}