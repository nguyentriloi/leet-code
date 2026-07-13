import java.util.*;

/*
 * Top K Frequent Elements
 * https://leetcode.com/problems/top-k-frequent-elements/
 *
 * Steps:
 *   1. Paste the exact method signature LeetCode gives you into this class.
 *   2. Solve it. See ../01-arrays-and-hashing/README.md for the pattern and hints.
 *   3. Test locally, then submit.
 *
 * Run:  javac 01-arrays-and-hashing/TopKFrequentElements.java && java -cp 01-arrays-and-hashing TopKFrequentElements
 *
 * Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.

Example 1:

Input: nums = [1,1,1,2,2,3], k = 2

Output: [1,2]
2 - 2
1 - 3
3 - 1
 */
public class TopKFrequentElements {

    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Integer>[] arr = new ArrayList[nums.length + 1];
        map.keySet().forEach(key -> {
            int frequency = map.get(key);
            if (arr[frequency] == null) {
                arr[frequency] = new ArrayList<>();
            }
            arr[frequency].add(key);
        });
        List<Integer> result = new ArrayList<>();
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] != null) {
                result.addAll(arr[i]);
            }
        }
        return result.stream().mapToInt(Integer::intValue).limit(k).toArray();
    }

    // TODO: paste the method signature from the problem and implement it here.

    public static void main(String[] args) {
        // TODO: call your method with the example inputs and print/verify the output.
        System.out.println(Arrays.toString(topKFrequent(new int[]{6,6,6,6,6,6,6,1,2,1,2,1,2,3,1,3,2}, 2)));
        System.out.println("TODO: add test cases for Top K Frequent Elements");
    }
}
