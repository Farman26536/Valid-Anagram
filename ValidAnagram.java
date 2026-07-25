import java.util.Arrays;
import java.util.Scanner;

public class ValidAnagram {

    public static boolean isAnagram(String str1, String str2) {

        // Remove spaces and convert to lowercase
        str1 = str1.replaceAll("\\s", "").toLowerCase();
        str2 = str2.replaceAll("\\s", "").toLowerCase();

        // If lengths are different, they cannot be anagrams
        if (str1.length() != str2.length()) {
            return false;
        }

        // Convert strings to character arrays
        char[] first = str1.toCharArray();
        char[] second = str2.toCharArray();

        // Sort both arrays
        Arrays.sort(first);
        Arrays.sort(second);

        // Compare each character
        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter the second string: ");
        String str2 = sc.nextLine();

        if (isAnagram(str1, str2)) {
            System.out.println("The given strings are valid anagrams.");
        } else {
            System.out.println("The given strings are not anagrams.");
        }

        sc.close();
    }
}