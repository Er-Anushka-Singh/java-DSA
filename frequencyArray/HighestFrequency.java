class HighestFrequency{

           public static void main(String [] args){

                  int [] a={ 1,3,2,5,4,5,6,6,3,1,2,4,5,6,1,3};
		  System.out.println(getHighFrequency(a));



        }
	public static int getHighFrequency(int [] a){
		int max= Integer.MIN_VALUE;
		int max1= Integer.MIN_VALUE;
		int min= Integer.MAX_VALUE;
		for(int x:a){
			if(x>max)
				max=x;
			
			else if(x<min)
				min=x;
			}
		int [] freq = new int[max-min+1];
  		for(int x: a){
			freq[x-min]++;
		}
		for(int x:freq){
			if(x>max1)
				max1=x;
		}

		return max1;

	}



}