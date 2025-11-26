class StringLength{
          public static void main(String [] args){
           String [] names = {"Mohan" , "Sohan","Nitin","Raju","Manmohan","Geeta"};
           countLength(names);
            }

           

            public static void countLength(String [] names){
              for(String name :names){
                   System.out.print(name.length()+" ");
                 }
                

          }

}