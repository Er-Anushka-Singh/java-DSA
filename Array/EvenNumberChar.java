class EvenNumberChar{

        public static void main(String[] args){

         String [] names={"Mohan" , "Sonu", "Rita", "Geeta","Manmohan"};
         evenNumberChar(names);
        }

       public static void evenNumberChar(String [] names){
                 int count=0;
                 for(String name:names){
                     if(name.length()%2==0){
                         System.out.println(name+" length is : "+name.length());
                         count++;
                      }
                  }

               System.out.println("Total such count : "+count);
         }



}