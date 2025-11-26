import java.util.Scanner;
class MaxConsecutiveN{

                  public static void main(String [] args){
                     Scanner sc = new Scanner(System.in);
                     int [] array = { 6,1,1,1,7,7,1,7,1,1};
                     display(array);
                     System.out.println("\nEnter the number to count consecutive : ");
                     int n = sc.nextInt();
                     System.out.println(maxConsecutive(array,n));
                   }


                public static int maxConsecutive(int [] arr,int n){
                   int tempCount=0;    int finalCount=0;
                   
                   for(int i=0;i<=arr.length-1;i++){
                       if(arr[i]==n){
                            tempCount++;
                             }
                       else{
                           if(tempCount>finalCount){
                                 finalCount=tempCount;
                                 tempCount=0;
                              }
                           

                          }
                   

                     }   
                    if(tempCount>finalCount){
                           finalCount=tempCount;
                        }                

                  return finalCount;
               }

               public static void display(int []arr){
                       for(int x:arr){
                          System.out.print(x+"  ");
                        }
                 }


}