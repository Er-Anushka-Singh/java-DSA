class BiggestElementAndFrequency{

		public static void main(String[]args){
			int [] a = {1,4,3,4,2,5,3,3,2,2,2,3,5};
			printBiggestElementAndFrequency(a);

		}
		public static void printBiggestElementAndFrequency(int[]a){
		  int max=Integer.MIN_VALUE;
		  int min=Integer.MAX_VALUE;
		  int max1=Integer.MIN_VALUE;
		  for(int x:a){
			if(x>max){
			    max=x;}
		        if(x<min){
			    min=x;}
		  }
		int [] freq=new int[max-min+1];
		for(int x:a){
		   freq[x-min]++; 	
		}
		for(int x:freq){
		    if(x>max1)
			max1=x;	
		} 
		for(int i=freq.length-1;i>=0;i--){
			if(freq[i]==max1){
			   System.out.println("Biggest element is : " +(i+min)+" and frequency is :"+freq[i]);
				return;
			}
		}

		}

}