import java.util.*;

/*
 * Group Anagrams
 * https://leetcode.com/problems/group-anagrams/
 *
 * Steps:
 *   1. Paste the exact method signature LeetCode gives you into this class.
 *   2. Solve it. See ../01-arrays-and-hashing/README.md for the pattern and hints.
 *   3. Test locally, then submit.
 *
 * Run:  javac 01-arrays-and-hashing/GroupAnagrams.java && java -cp 01-arrays-and-hashing GroupAnagrams
 * Input: strs = ["eat","tea","tan","ate","nat","bat"]
 * Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
 */
public class GroupAnagrams {

    // TODO: paste the method signature from the problem and implement it here.

    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] arrayKey = str.toCharArray();
            Arrays.sort(arrayKey);
            String sortedKey = new String(arrayKey);
            map.computeIfAbsent(sortedKey, _ -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        // TODO: call your method with the example inputs and print/verify the output.
        System.out.println(groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
        System.out.println("TODO: add test cases for Group Anagrams");
    }
}
