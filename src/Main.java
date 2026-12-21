
public class Main {
    public static void main(String[] args) {

       // readStringInUpperCase("Salam");
       // countCharacterOccurrences("Salam",'a');
       // concatenateStrings("Salam","Dunya");
       // System.out.println(areAnagrams("listen", "silent"));
       // System.out.println(areAnagrams("aab", "abb"));
        System.out.println(isPalindrome("level"));
        System.out.println(isPalindrome("hello"));
        System.out.println(isPalindrome("madam"));
        System.out.println(isPalindrome("java"));
    }
    public static void readStringInUpperCase(String text)
    {
        System.out.println(text.toUpperCase());
    }
    public  static  void countCharacterOccurrences(String text ,char x)
    {
        int count=0;
        for(int i =0; i<text.length();i++)
        {
            if(text.charAt(i)==x)
            {
                count++;
            }
        }
        System.out.println(count);
    }
    public  static  void concatenateStrings(String text, String text2)
    {
       // String result = text+" "+text2;
        System.out.println(text.concat(" ").concat(text2));
    }
    public static boolean areAnagrams(String first, String second) {

        if (first.length() != second.length()) {
            return false;
        }

        char[] firstArray = first.toCharArray();
        char[] secondArray = second.toCharArray();

        for (int i = 0; i < firstArray.length; i++) {
            boolean found = false;

            for (int j = 0; j < secondArray.length; j++) {

                if (firstArray[i] == secondArray[j]) {
                    secondArray[j] = '\0';
                    found = true;
                    break;
                }
            }

            if (!found) {
                return false;
            }
        }

        return true;
    }
    public static boolean isPalindrome(String word)
    {
        char[] 	originalArray= word.toCharArray();
        char[] 	reverseArray=new char[	originalArray.length];
        int index=0;
        for(int i =	originalArray.length-1 ;i>=0;i--)

        {
            	reverseArray[index]=	originalArray[i];
            index++;
        }
        int matchingCount =0;
        for(int z=0;  z<	originalArray.length;z++)
        {
            if (	originalArray[z]==	reverseArray[z])
            {
                matchingCount++;
            }
        }
        if(matchingCount ==	originalArray.length)
        {
            return true;
        }
        else {
            return false;
        }
    }
}