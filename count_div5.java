class count_div5{
public static void main (String[] args){
int count=0;
for (int i=1;i<=100;i++){
	if (i%5==0){
		count = count+1;
	}
}
System.out.print("Count of numbers div by 5 bw 1 to 100: "+count);

}
}