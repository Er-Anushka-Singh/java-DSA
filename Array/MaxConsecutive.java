class MaxConsecutive{

                  public static void main(String [] args){
                    int [] array = { 6,1,1,1,7,7,1,1,1,1};
                     System.out.println(maxConsecutive(array));
                   }


                public static int maxConsecutive(int [] arr){
                   int tempCount=0;    int finalCount=0;
                   int a = arr[0];
                   for(int i=0;i<=arr.length-1;i++){
                       if(arr[i]==a){
                            tempCount++;
                             }
                       else{
                           if(tempCount>finalCount){
                                 finalCount=tempCount;
                              }
                           else{
                                tempCount=0;
                                tempCount++;
                                a=arr[i];

                             }

                          }
                   

                     }   
                    if(tempCount>finalCount){
                           finalCount=tempCount;
                        }                

                  return finalCount;
               }

}