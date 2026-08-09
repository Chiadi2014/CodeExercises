import java.util.*;
public class Anagrams {
    public static void main(String[] args) {
        String anagram1 = "Silent";
        String anagram2 = "Listen";    
         //Convert to lowercase straight away to handle capitalization correctly
    char[] wordArray = anagram1.toLowerCase().toCharArray();
    char[] wordArray2 = anagram2.toLowerCase().toCharArray();
    boolean checkWord;
    //If lengths match, sort and compare content properly
    if (anagram1.length() == anagram2.length()) {
        Arrays.sort(wordArray);
        Arrays.sort(wordArray2);
        // Use Arrays.equals() and assign the result to your boolean
        checkWord = Arrays.equals(wordArray, wordArray2);
          if (checkWord == true){
            System.out.println("Both words are annagrams");
          }
          else {
                System.out.println("Both words are not annagrams");
          }                   
    } else {
        checkWord = false;
        System.out.println("Both words are not annagrams");
    }       
    System.out.println(checkWord);
      String [] anagramArray  = {"tar", "rat", "art", "meats", "steam"};
      List<List<String>> wordsGrouped = wordsGrouped(anagramArray);
         System.out.println(wordsGrouped);
    }
    public static List< List<String>> wordsGrouped(String []word){
        HashMap<String, List<String>> groupWordMap = new HashMap<>();
        for (String actualWord : word) {
            // Clean the word by removing the intentional trailing comma for sorting
            String cleanWord = actualWord.replaceAll(",$", "");         
            // Sort the characters of the clean word alphabetically
            char[] chars = cleanWord.toCharArray();
            Arrays.sort(chars);
            String sortedKey = new String(chars);          
            // If the key doesn't exist, create a new list in the map
            if (! groupWordMap.containsKey(sortedKey)) {
                 groupWordMap.put(sortedKey, new ArrayList<>());
            }        
            //Add the ORIGINAL word (with the comma intact) to the list
             groupWordMap.get(sortedKey).add(actualWord);
        }       
        //Return all the grouped lists as a list of lists
        return new ArrayList<> (groupWordMap.values());
    }
}