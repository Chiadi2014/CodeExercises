import java.util.*;
public class Pangrams {


    public static void main (String [] args){

/*A pangram is a sentence that contains all 26 letters of the English alphabet. 
One of the most well-known examples of a pangram is, “The quick brown fox jumps 
over the lazy dog.” Create a pangram checker that returns a Boolean TRUE if an 
input string is a pangram and FALSE if it isn’t.
For an added pangram challenge, create a perfect pangram checker. A perfect pangram
 is a sentence that uses each letter of the alphabet only once, such as, “Mr. Jock, 
TV quiz Ph.D., bags few lynx.”
*/




         String possiblePangram = "The quick brown fox jumps over the lazy dog.";
         Pangrams pang = new Pangrams();
         boolean pangAnswer = pang.isPangram(possiblePangram);
         

        //System.out.println(pangAnswer + "This sentence is a pangram");

        if (pangAnswer == true){
            ///System.out.println(pangAnswer + "This sentence is a pangram");
             pangAnswer =  pang.perfectAnagram(possiblePangram);
               if (pangAnswer == true)
                      System.out.println("This Sentence is a perfect pangram.");
                else 
                    System.out.println("This sentence is a pangram but not a perfect pangram.");
               
        }

        else {
                     System.out.println("This sentence is not a  pangram");
        }
    }


    //Checks if the sentence is a pangram 
   public boolean isPangram(String word) {
    // 1. Clean the input and force lowercase
    String cleanInput = word.replaceAll("[^a-zA-Z]", "").toLowerCase();
    
    // 2. Add characters straight to the set
    HashSet<Character> characterSet = new HashSet<>();
    for (int i = 0; i < cleanInput.length(); i++) {
        characterSet.add(cleanInput.charAt(i));
    }
    
    // 3. If the set has 26 elements, it contains every letter a-z
    return characterSet.size() == 26;
}

// checks if it is a perfect pangram
   public boolean perfectAnagram(String word) {
    // Array to track if a letter a-z has already appeared
    boolean[] lettersSeen = new boolean[26];
    int uniqueCount = 0;
    
    String cleanInput = word.toLowerCase();

    for (int i = 0; i < cleanInput.length(); i++) {
        char ch = cleanInput.charAt(i);
        
        if (ch >= 'a' && ch <= 'z') {
            int index = ch - 'a'; // Maps 'a'->0, 'b'->1, ..., 'z'->25
            
            // CRITICAL: If we've seen this letter before, it's not a perfect anagram
            if (lettersSeen[index]) {
                return false; 
            }
            
            lettersSeen[index] = true;
            uniqueCount++;
        }
    }

    // Returns true only if all 26 letters appeared exactly once
    return uniqueCount == 26;
  }
}
