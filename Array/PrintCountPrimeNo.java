class PrintCountPrimeNo{

              public static void main(String [] args){
                    int [] array={10,11,20,21,30,31,40,41};
                    printCountPrimeNumber(array);



                  }



             public static void printCountPrimeNumber(int [] arr){
                  int count=0;
                 
                       for(int i=0;i<=arr.length-1;i++){
				if(isPrime(arr[i])){
			           System.out.print(arr[i]+"  ");
					count++;
				}
			else{
				continue;
			}

			
                             
                       
                   }
                 System.out.print("\nTotal such count of prime number : "+count);



               }

              public static boolean isPrime(int n){
                     if(n<2){
                         return false;
                          }
                    else if(n==2||n==3){
                           return true;

                          }
                   else if(n%2==0){
                          return false;
                           }  

                  for(int i=3;i*i<=n;i+=2){

                      if(n%i==0){
                          return false;
                          }

                      }
                   return true;
     }







}