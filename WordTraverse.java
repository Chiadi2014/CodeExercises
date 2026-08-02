import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class WordTraverse {
private static final Pattern SPECIAL_CHAR_PATTERN = Pattern.compile("[^a-zA-Z0-9]");
     public static void main(String[] args)
      {

/*For this challenge, the input is a string of words, and the output should be the words 
in reverse but with the letters in the original order. For example, the string “Dog bites 
man” should output as “man bites Dog.”After you’ve solved this challenge, try adding sentence
 capitalization and punctuation to your code. So, the string “Codecademy is the best!” should
  output as “Best the is Codecademy!”

*/
String traverse= new String();
String words = "Codeacademy! is the best.";
char lastChar=0; 


/* If the last Character in the string has a special character, then assign 
to a char primive data type and trim the special character form the string words.
*/ 

if (!Character.isLetterOrDigit((words.charAt(words.length() -1))))
{
     lastChar = (words.charAt(words.length() -1));
     words =  words.substring(0, words.length() - 1);
}

//Create an array and assign the words.split because the split method always returns an array.
 String[] wordy = words.split(" "); 


System.out.println(words+ "uhhyyyuu");

 //Create a loop to traverse the word from the array to a new stringfrom the end of the array to the front 
for(int i=wordy.length -1; i >=0;i--){
     if(i!=0){
       traverse +=  (wordy[i]) + " " ;
     }
     else 
     
           /*
            Check if the lastChar variable has a value in it 
           and if it does that means we have a special character at the end of the word. 
            */
          if (lastChar != 0){
               Matcher matcher = SPECIAL_CHAR_PATTERN.matcher(wordy[i]);
               if (matcher.find()){
                    /*After the word has been traversed, check if the new last word has the same special character
                     * as lastChar. if it is the same only use it once and if it is not include both.
                     */
                    if (matcher.equals(lastChar)) // 
                          traverse +=wordy[i];
                    else{
                         traverse +=wordy[i]+lastChar;
                    }    
               }
               else {
                       traverse +=wordy[i]+lastChar;
               }

              
           }
          else {
              traverse +=  (wordy[i]);// this is to make sure you dont add the space  at the end of the word.
          }

         
}

    


traverse = traverse.substring(0,1).toUpperCase()+ traverse.substring(1);
 System.out.println(traverse);

       // System.out.println("Hello, Chiadikaobi!");
     }
}
