class Palindromic{

             public static void main(String[] args){
              int [] a ={10,20,30,40,30,20,10};

               if(isPalindromic(a)){
                    System.out.println("Yes ! It is palindromic");
                        }
               else{
                  System.out.println("Not ! a palindromic");
                  }

                   }

             public static boolean isPalindromic(int [] arr){
                  int start=0;   int end=arr.length-1;
                    while(start<end){
                        if(arr[start]!=arr[end])
                            return false;
                    start++;
                    end--;
                    }
               return true;

                 }






}