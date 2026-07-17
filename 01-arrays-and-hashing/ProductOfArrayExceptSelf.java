import java.util.Arrays;

/*
 * Product of Array Except Self
 * https://leetcode.com/problems/product-of-array-except-self/
 *
 * Steps:
 *   1. Paste the exact method signature LeetCode gives you into this class.
 *   2. Solve it. See ../01-arrays-and-hashing/README.md for the pattern and hints.
 *   3. Test locally, then submit.
 *
 * Input: nums = [1,2,3,4]
 *
 * prefix [1,2,6,24]
 * suffix []
Output: [24,12,8,6]
*
 * Run:  javac 01-arrays-and-hashing/ProductOfArrayExceptSelf.java && java -cp 01-arrays-and-hashing ProductOfArrayExceptSelf
 */
public class ProductOfArrayExceptSelf {

    // TODO: paste the method signature from the problem and implement it here.

    public static int[] productExceptSelf(int[] nums) {
        int length = nums.length;
//        int[] leftArray = new int[length];
//        leftArray[0] = 1;
//        for (int i = 1; i < length; i++) {
//            leftArray[i] = leftArray[i - 1] * nums[i - 1];
//        }
//
//        int[] rightArray = new int[length];
//        rightArray[length - 1] = 1;
//        for (int i = length - 2; i >= 0; i--) {
//            rightArray[i] = rightArray[i + 1] * nums[i + 1];
//        }

        int[] result = new int[length];
        result[0] = 1;
        for (int i = 1; i < length; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }
        int right = 1;
        for (int i = length - 2; i >= 0; i--) {
            right *= nums[i+1];
            result[i] = result[i] * right;
        }
        return result;

    }

    public static void main(String[] args) {
        // TODO: call your method with the example inputs and print/verify the output.
        System.out.println(Arrays.toString(productExceptSelf(new int[]{1, 2, 3, 4})));
        System.out.println("TODO: add test cases for Product of Array Except Self");
    }
}
