class SmallElementAndFrequency{

		public static void main(String [] args){
			int []a={ 1,4,2,5,1,2,2,2,3,4,5,5,5,2,1,1,5,3};
			printSmallElementAndFrequency(a);
		}

		public static void printSmallElementAndFrequency(int [] a){
				int max= Integer.MIN_VALUE;
				int min= Integer.MAX_VALUE;
				int max1= Integer.MIN_VALUE;
				for(int x:a){
					if(x>max)
						max=x;
					else if(x<min)
						min=x;
				}

				int []freq= new int[max-min+1];
				for(int x:a){
					freq[x-min]++;
				}
				for(int x:freq){
					if(x>max1)
					     max1=x;
				}
				for(int i=0;i<=freq.length-1;i++){
					if(freq[i]==max1){
					System.out.println("Element is : "+(i+min)+" and frequency is : "+freq[i]);
					return;
					}
				

				}


				


		}


}
}














