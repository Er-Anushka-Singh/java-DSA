package array;

public class ConcatenationArray {

	 public static void main(String [] args){

         int [] a = {1,2,1};
          
          concatnate(a);
          display(a);

        }


      public static int[] concatnate(int [] arr){
           int[] result = new int[arr.length*2];
           for(int i=0; i<=arr.length-1;i++){
               result[i]=arr[i];
               result[i+arr.length]=arr[i];
             
            }
        
         return result;
       }

     public static void display(int []arr){
          for(int x : arr){
                 System.out.print(x+" ");
            }

            }  

}
