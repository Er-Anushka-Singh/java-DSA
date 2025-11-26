class FrequencyInRange{

		public static void main(String [] args){
			int [] a={1,5,44,6,45,78,98,34,5,44,6,45,78,98,1,45,44};
			display(a);
			int [] freq=frequencyInRange(a);
			System.out.println("\nFrequency of array : ");
			display(freq);


		}
		public static int [] frequencyInRange(int [] a){
			int max = Integer.MIN_VALUE;
     			int min = Integer.MAX_VALUE;
			for(int x:a){
				if(x>max){
 					max=x;
				}
				else if(x<min){
			   		min=x;
				}
			}
			int [] freq= new int[max-min+1];
			for(int x:a){
				freq[x-min]++;
			}
		return freq;
		}

		public static void display(int []a){
			for(int x:a){
				System.out.print(x+"  ");
			}
		}

}