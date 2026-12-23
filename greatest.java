class greatest{
public static void main (String[] args){
int no1 = 2024;
int no2 = 2084;
int no3 = 1345;
int maximum = 0;
if (no1>no2){
	maximum = no1;
}
else if (no2>no1){
	maximum = no2;
}
else if (no3>maximum){
	maximum = no3;
}
System.out.print("Maximum number is "+maximum);
}
}