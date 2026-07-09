# 02 · Two Pointers

**Days 4–5.** Two indices walking through a (usually **sorted**) array. Turns many O(n²)
brute forces into O(n) with O(1) extra space.

## Key ideas
- **Opposite ends:** `left = 0`, `right = n-1`, move inward. Great for pair-sum in a sorted
  array, palindromes, and "widest/best container" problems.
- **Decide which pointer to move** by comparing to the target: sum too small → move `left`
  right; too big → move `right` left.
- For **3Sum**, fix one element and two-pointer the rest; sort first and skip duplicates.

## Java you need
```java
int l = 0, r = nums.length - 1;
while (l < r) {
    int sum = nums[l] + nums[r];
    if (sum == target) { /* found */ }
    else if (sum < target) l++;
    else r--;
}
Arrays.sort(nums);               // two pointers usually needs sorted input
```

## Problems
| Problem | Difficulty | Pattern |
|---------|-----------|---------|
| [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | ends moving inward |
| [Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | Medium | sorted pair sum |
| [3Sum](https://leetcode.com/problems/3sum/) | Medium | fix one + two pointers |
| [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | move the shorter wall |
