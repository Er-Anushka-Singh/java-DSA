class PalindromeNoInArray{

              public static void main(String [] args){
                    int [] array={101,110,202,121,30,431,1,141};
                    palindromeNumber(array);
                   



                  }



             public static void palindromeNumber(int [] arr){
                   int count =0;
                  for(int i=0;i<=arr.length-1;i++){
                       int n=arr[i];
                       int rev=0;
                       while(arr[i]>0){
                           rev=rev*10+arr[i]%10;

                       arr[i]/=10;
                       }
                    if(rev==n){
                        System.out.print(n+" ");
                        count++;
                        }
                    
               }
            System.out.println("\nTotal such Palindrome Number : "+count);

            }          
}