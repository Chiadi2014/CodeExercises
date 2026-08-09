import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WordSearch {
    public static void main(String[] args) {
        
/*For a given input string, return a Boolean TRUE if the string starts with a given 
input word. So, for an input string of “hello world” and input word “hello,” the 
program should return TRUE.
For a more advanced word searcher, create a program that returns the number of times
 a word appears in an input string. For example, given an input word “new” and an input
  string “I’m the new newt,” the program should return a value of 2.
*/
   String sentence = "I’m the new newt";
   String word = "new";
   Matcher matcher = Pattern.compile(Pattern.quote(word)).matcher(sentence);
  long occurrence = matcher.results().count(); // .count returns long

        if (occurrence > 0) {
            System.out.println(word + " exists in the sentence and it occurs " + occurrence + " times");
        }
    
    }
}