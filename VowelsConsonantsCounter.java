public class VowelsConsonantsCounter {

    public static void main(String[] args) {
        String input = "I love CodeAcademy!";
        int vowelsCount = 0;
        int consonantsCount = 0;

        for (char c : input.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                if ("aeiou".indexOf(c) != -1) {
                    vowelsCount++;
                } else {
                    consonantsCount++;
                }
            }
        }

        System.out.println("Number of Vowels: " + vowelsCount);
        System.out.println("Number of Consonants: " + consonantsCount);
    }

}
