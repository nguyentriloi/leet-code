/*
 * Contains Duplicate
 * https://leetcode.com/problems/contains-duplicate/
 *
 * Steps:
 *   1. Paste the exact method signature LeetCode gives you into this class.
 *   2. Solve it. See ../01-arrays-and-hashing/README.md for the pattern and hints.
 *   3. Test locally, then submit.
 *
 * Run:  javac 01-arrays-and-hashing/ContainsDuplicate.java && java -cp 01-arrays-and-hashing ContainsDuplicate
 */

/*
* Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.
Example 1:

Input: nums = [1,2,3,1]

Output: true

Explanation:

The element 1 occurs at the indices 0 and 3.

Example 2:

Input: nums = [1,2,3,4]

Output: false

Explanation:

All elements are distinct.

Example 3:

Input: nums = [1,1,1,3,3,4,3,2,4,2]

Output: true



Constraints:

1 <= nums.length <= 105
-109 <= nums[i] <= 109
* */

import java.util.HashSet;
import java.util.Set;



public class ContainsDuplicate {

    // TODO: paste the method signature from the problem and implement it here.

        public static boolean containsDuplicate(int[] nums) {
            Set<Integer> set = new HashSet<>();
            for (int i: nums) {
                if (set.contains(i)) {
                    return true;
                }
                set.add(i);
            }
            return false;
        }

    public static void main(String[] args) {
        System.out.println(containsDuplicate(new int[]{1,2,3,1}));
        System.out.println(containsDuplicate(new int[]{1,2,3,4}));
        System.out.println(containsDuplicate(new int[]{1,1,1,3,3,4,3,2,4,2}));
        // TODO: call your method with the example inputs and print/verify the output.
        System.out.println("TODO: add test cases for Contains Duplicate");
    }
}
