class LargestString{

            public static void main(String [] args){
                   String [] names = {"Mohan" ,"Sohan","Rohan","Manmohan"};
                   largestString(names);
                   



                 }


        public static void largestString(String [] names){
                 int bigString= names[0].length();
                 for(String name:names){
                       if(bigString<name.length())
                            bigString=name.length();

                     }
                 System.out.println(bigString);

               }




}