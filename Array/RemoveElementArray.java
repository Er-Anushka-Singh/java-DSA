import java.util.Scanner;
class RemoveElementArray{

            public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		int [] array={10,20,30,40,50,60,70};
		display(array);
		System.out.println("\nEnter the index  : ");
		int index = sc.nextInt();
		array = removeElementFromArray(array,index);
		display(array);



           }



	public static int [] removeElementFromArray(int a[] , int index){

		if(index<0||index>a.length-1){
			System.out.println("Give the valid index");
			return a;
		}
		int [] b = new int [a.length-1];
		for(int i=0;i<b.length;i++){
			if(index>i){
				b[i]=a[i];
			}	
			else{
				b[i]=a[i+1];
			}
		}

		return b;

	}


	public static void display(int []a){

		for(int x:a){
			System.out.print(x+"  ");
			}

	}






}