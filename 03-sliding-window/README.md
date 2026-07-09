# 03 · Sliding Window

**Days 5–6.** A window `[left, right]` over an array/string that grows and shrinks. The go-to
for "longest/shortest/best **contiguous** subarray or substring" problems.

## Key ideas
- **Expand** `right` to include more; **shrink** `left` when the window breaks a constraint.
- Keep a running summary of the window (a count map, a running sum, a max frequency) so each
  step is O(1) — the whole scan is **O(n)** even though the window resizes.
- Two flavors: **fixed-size** window (k) vs **variable-size** (grow/shrink to stay valid).

## Java you need
```java
int left = 0;
Map<Character, Integer> window = new HashMap<>();
for (int right = 0; right < s.length(); right++) {
    // add s.charAt(right) to the window
    while (/* window invalid */) {
        // remove s.charAt(left) from the window
        left++;
    }
    best = Math.max(best, right - left + 1);
}
```

## Problems
| Problem | Difficulty | Pattern |
|---------|-----------|---------|
| [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | track min-so-far / window |
| [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | shrink on duplicate |
| [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | Medium | window size − maxFreq ≤ k |
