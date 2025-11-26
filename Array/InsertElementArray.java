import java.util.Scanner;
class InsertElementArray{
		public static void main(String [] args){
			Scanner sc = new Scanner(System.in);
			int [] a ={10,20,30,40,50,60,70};
			display(a);
			System.out.println("\nEnter the index : ");
			int index= sc.nextInt();
			System.out.println("Enter the value : ");
			int val= sc.nextInt();
			a = insertElementInArray(a,index,val);
			display(a);
			

		}

	public static int [] insertElementInArray(int [] a ,int index, int val){
			if(index<0 || index>a.length){
				System.out.println("Element doesn't insert give a valid index");
				return a;
			}
			int []b = new int[a.length+1];
			b[index]=val;
			for(int i=0; i<b.length;i++){
			if(i<index){
				b[i]=a[i];
				}	
			else if(index<i){
				b[i]=a[i-1];
			}
			}
		  return b;
		}


		public static void display(int[] a){
			for(int x : a){
				System.out.print(x+"  ");
			}

		}


}