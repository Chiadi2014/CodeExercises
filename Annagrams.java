import java.util.*;
public class Annagrams {



    public static void main(String[] args) {
        String annagram1 = "Silent";
        String annagram2 = "Listen";
        
        char [] wordArray = annagram1.toCharArray();
        char [] wordArray2 = annagram2.toCharArray();
        boolean checkWord = false;
            if(annagram1.length() != annagram2.length()){

                 checkWord = false;
            }
            else {
                checkWord= true;
                 Arrays.sort(wordArray);
                 Arrays.sort(wordArray2);

               wordArray.equals(wordArray2);
            }
                
                
         
            System.out.println(checkWord);



         String [] dummyArray  = {"tar", "rat", "art", "meats", "steam"};
         //List<List<String>> wordsGrouped=  wordsGrouped(dummyArray);

          List<List<String>> wordsGrouped = wordsGrouped(dummyArray);

         System.out.println(wordsGrouped);

    }

    public static List< List<String>> wordsGrouped(String []word){
        HashMap<String, List<String>> groupWordMap = new HashMap<>();

 for (String actualWord : word) {
            // 1. Clean the word by removing the intentional trailing comma for sorting
            String cleanWord = actualWord.replaceAll(",$", "");
            
            // 2. Sort the characters of the clean word alphabetically
            char[] chars = cleanWord.toCharArray();
            Arrays.sort(chars);
            String sortedKey = new String(chars);
            
            // 3. If the key doesn't exist, create a new list in the map
            if (! groupWordMap.containsKey(sortedKey)) {
                 groupWordMap.put(sortedKey, new ArrayList<>());
            }
            
            // 4. Add the ORIGINAL word (with the comma intact) to the list
             groupWordMap.get(sortedKey).add(actualWord);
        }
        
        // Return all the grouped lists as a list of lists
        return new ArrayList<> (groupWordMap.values());
    }


    }


