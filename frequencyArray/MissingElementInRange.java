import java.util.Scanner;
class MissingElementInRange{
		public static void main(String []args){
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the size : ");
			int size=sc.nextInt();
			int [] a=new int[size];
			for(int i=0;i<=a.length-1;i++){
				System.out.print("Enter the element : ");
			        int num=sc.nextInt();
				a[i]=num;
			}
			
			missingElementInRange(a);

		}

		public static void missingElementInRange(int []a){
			int max= Integer.MIN_VALUE;
			int min=Integer.MAX_VALUE;
			for(int x:a){
				if(x>max)
				     max=x;
				if(x<min)
				     min=x;
			}
			int [] freq=new int[max-min+1];
			for(int x:a){
				freq[x-min]++;
			}
			for(int i=0;i<=freq.length-1;i++){
				if(freq[i]==0){
					System.out.print((i+min)+"  ");
				}
			}

		}




}





