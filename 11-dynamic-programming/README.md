# 11 · Dynamic Programming

**Days 26–28.** The hardest beginner topic — take it slow. DP = **break a problem into
overlapping subproblems and cache their answers** so you never recompute one.

## Key ideas
- **Spot it:** the problem asks for a max/min/count/"is it possible", and a choice now affects
  future choices. Naive recursion recomputes the same states → cache them.
- **Two directions, same recurrence:**
  - **Top-down (memoization):** recursion + a `memo` map/array.
  - **Bottom-up (tabulation):** fill a `dp[]` array from base cases upward.
- **Recipe:** (1) define the state — what does `dp[i]` *mean*? (2) write the recurrence — how does
  `dp[i]` come from smaller states? (3) set base cases. (4) decide the fill order.
- **1D DP** (House Robber, Coin Change) first; **2D DP** (Unique Paths, LCS) uses a grid `dp[i][j]`.
- Many 1D DPs only need the last one or two values → O(1) space.

## Java you need
```java
int[] dp = new int[n + 1];
Arrays.fill(dp, -1);                 // memo sentinel, or base values for tabulation
dp[0] = base0; dp[1] = base1;
for (int i = 2; i <= n; i++) dp[i] = f(dp[i - 1], dp[i - 2]);

int[][] grid = new int[m][n];        // 2D DP table
```

## Problems
| Problem | Difficulty | Pattern |
|---------|-----------|---------|
| [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | 1D DP (Fibonacci) |
| [House Robber](https://leetcode.com/problems/house-robber/) | Medium | take vs skip |
| [House Robber II](https://leetcode.com/problems/house-robber-ii/) | Medium | circular → two passes |
| [Coin Change](https://leetcode.com/problems/coin-change/) | Medium | unbounded, min coins |
| [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) | Medium | expand around center / DP |
| [Unique Paths](https://leetcode.com/problems/unique-paths/) | Medium | 2D grid DP |
| [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | Medium | 2D DP on two strings |
