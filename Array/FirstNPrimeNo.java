import java.util.Scanner;
class FirstNPrimeNo{

              public static void main(String [] args){
                   Scanner sc = new Scanner(System.in);
                    System.out.println("Enter the size of array : ");
                    int size=sc.nextInt();
                    int [] array= new int[size];
                    for(int i=0; i<size;i++){
                          System.out.print("Enter the element : " );
                          int num=sc.nextInt();
                          array[i]=num;
                     }
                   System.out.println("Enter the n number : ");
                   int n = sc.nextInt();
                   printNPrimeNo(array,n);

                  }



             public static void printNPrimeNo(int [] arr,int n){
                  int count=0;
                  if(count<=n){
                  for(int i=0;i<=arr.length-1;i++){
                       if(arr[i]<2){
                            continue; 
                            }
                      else if(arr[i]==2|| arr[i]==3){
                             System.out.print(arr[i]+"  ");
                             count++;
                             }
                      else if(arr[i]%2==0){
                             continue;
                            }
                      else {
                       for(int j=3; j*j<=arr[i];j+=2){
                              if(arr[i]%j==0){
                                   continue;
                                  }

                             }
                          
                               System.out.print(arr[i]+"  " );
                                    count++;
                             }
                       
                   }
                 
             System.out.println("\nTotal such count is : "+count);
             return;
                  }
               }
            


}