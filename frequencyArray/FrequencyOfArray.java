class FrequencyOfArray{

             public static void main(String  [] args){

			int [] a ={1,3,2,5,3,5,1,4,4,3,2,4,5};
			display(a);
			int []b = frequencyOfArray(a);
			System.out.println("\nFrequency of the array : ");
			display(b);


     		}

		public static int [] frequencyOfArray(int [] a){
			int max = Integer.MIN_VALUE;
			int min = Integer.MAX_VALUE;

			for(int x: a){
				if(x>max){
					max=x;
				}
				else if(x<min){
					min=x;
				}
			} 
			int [] freq = new int[max-min+1];
				for(int x:a){
					freq[x-min]++;
				}
				
			
		return freq;
		}

		public static void display(int [] a){
			for(int x:a){
				System.out.print(x+"  ");
			}
		}

		 





}