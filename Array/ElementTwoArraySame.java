class ElementTwoArraySame{

        public static void main(String [] args){
        int []a = {10,20,30,40,50,60,70};
		int [] b = {10,20,30,40,50,80,70,};
		if(twoArraySame(a,b)){
			System.out.println(" Yes ! Two Array element are same ");
		}
		else{
			System.out.println("No ! Two Array element are not same ");
		}



            }
	public static boolean twoArraySame(int []a, int[]b){

		for(int i=0; i<=a.length-1;i++){
                    if(a[i]!=b[i])
                         return false;


                  }		
	
		return true;
 	}




 }