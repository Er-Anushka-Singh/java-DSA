import java.util.Scanner;
class FirstNPalindrome{

		public static void main(String [] args){
 			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the size of array ");
			int size= sc.nextInt();
			int [] a = new int[size];
			for(int i=0;i<=a.length-1;i++){
				System.out.print("Enter the element : " );
				int e = sc.nextInt();
				a[i]=e;
			}
			System.out.println("\nEnter the first n number : ");
			int n = sc.nextInt();
			
			printPalindrome(a,n);

		}
	
		public static void printPalindrome(int []a , int n){

			int count =0;
			    for(int i=0;i<=a.length-1;i++){
			if(count<n){
				int temp=a[i];
				int rev=0;
				while(a[i]>0){
					rev = rev*10+a[i]%10;
				a[i]/=10;
					}
				if(rev==temp){
					System.out.print(temp+"  ");
   					count++;
					}
				
				}	

			}


	
			}









}