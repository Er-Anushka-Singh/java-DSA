class NonRepeatingElement{
		public static void main(String [] args){
			int [] a={1,2,3,4,5,1,3,2,4,5};
			System.out.println(firstNonRepeating(a));

		}

 		public static int firstNonRepeating(int []a){
			int max=Integer.MIN_VALUE;
			int min=Integer.MAX_VALUE;
			for(int x:a){
				if(x>max)
				     max=x;
				else if(x<min)
					min=x;

			}
			int []freq=new int[max-min+1];
			for(int x:a){
				freq[x-min]++;
			}
			for(int i=0;i<=freq.length-1;i++){
				if(freq[i]==1){
					return i;
				}
			}
			
		return -1;

		}



}