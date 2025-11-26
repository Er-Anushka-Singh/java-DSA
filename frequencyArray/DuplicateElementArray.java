class DuplicateElementArray{

   		public static void main(String [] args){
			int []a = {4,5,7,8,5,4,10,9};
			duplicateElement(a);

		}

		public static void duplicateElement(int []a){
			int max=Integer.MIN_VALUE;
			int min = Integer.MAX_VALUE;
			for(int x:a){
				if(x>max)
				    max=x;
				if(x<min)
				    min=x;
			}
			int [] freq= new int[max-min+1];
			for(int x:a){
				freq[x-min]++;
			}
			int count=0;
			for(int i=0;i<=freq.length-1;i++){
					if(freq[i]>1){
					System.out.print((min+i)+"  ");
					
				}
			}


		}




}