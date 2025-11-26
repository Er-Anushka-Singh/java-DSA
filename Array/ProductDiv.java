class ProductDiv{

       public static void main(String [] args){
            int [] originalArray= {2,5,4,3,6};
             productDiv(originalArray);



            }
     public static void productDiv(int [] arr){
           int product = getProduct(arr);
            for(int x :arr){
                 System.out.print(product/x+"  ");
 
               }


          }

       public static int getProduct(int [] arr){
            int product =1;
            for(int p : arr){
                product =p*product;
              }
            return product;


               }







}