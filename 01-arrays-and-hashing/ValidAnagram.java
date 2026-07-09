import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/*
 * Valid Anagram
 * https://leetcode.com/problems/valid-anagram/
 *
 * Steps:
 *   1. Paste the exact method signature LeetCode gives you into this class.
 *   2. Solve it. See ../01-arrays-and-hashing/README.md for the pattern and hints.
 *   3. Test locally, then submit.
 *
 * Run:  javac 01-arrays-and-hashing/ValidAnagram.java && java -cp 01-arrays-and-hashing ValidAnagram
 */
public class ValidAnagram {

    // TODO: paste the method signature from the problem and implement it here.

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> firstString = new HashMap<>();
        Map<Character, Integer> secondString = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            firstString.put(s.charAt(i), firstString.getOrDefault(s.charAt(i), 0) + 1);
            secondString.put(t.charAt(i), secondString.getOrDefault(t.charAt(i), 0) + 1);
        }
        if (firstString.size() != secondString.size()) return false;
        return firstString.entrySet()
                .stream()
                .allMatch(entry -> Objects.equals(entry.getValue(), secondString.get(entry.getKey())));
    }

    public static void main(String[] args) {
        // TODO: call your method with the example inputs and print/verify the output.

        System.out.println(isAnagram("anagram", "nagaram"));
        System.out.println(isAnagram("rat", "car"));
        System.out.println("TODO: add test cases for Valid Anagram");
    }
}
