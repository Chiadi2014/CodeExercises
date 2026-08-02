public class NthPlaceWordSearch {
   public static void main(String[] args){
    /* Starting with an input string of words, find the second-to-last word of the string. 
    For example, an input of “I love Codecademy” should return “love.”
    ***To make your program more challenging, allow for a second numerical input, n, that results in returning the 
     nth word of a string. So, for the string  “I can program in Java” and n = 3, the output should be the third word, “program.”
    */
       
     
     String words = "I can program in Java";
       int numSearch = 1;
       String [] wordSearch = words.split (" ");

       System.out.println(wordSearch[wordSearch.length - 2]); // find second to last element
       System.out.println(wordSearch[numSearch]);// for nth element
      
      
       


        
       }




   }
}
