# 30-Day Algorithms & Data Structures Roadmap (Beginners · Java)

A structured month to go from "I know a `for` loop" to "I can recognize and solve the
core interview patterns." Inspired by the [NeetCode.io](https://neetcode.io) *Algorithms &
Data Structures for Beginners* course and the [NeetCode 150](https://neetcode.io/practice)
problem list, tuned for **~1–2 hours a day** (about 2–3 problems/day, ~70 total).

---

## How to use this repo

Each numbered folder is one topic and has a `README.md` with a short concept summary plus its
problem list. The daily loop:

1. **Study (15–25 min)** — read the topic `README.md`. Understand the pattern *before* coding.
2. **Attempt (30–60 min)** — for each of today's problems, copy `templates/Solution.java`
   into the topic folder, rename it to the problem (e.g. `TwoSum.java`), and solve it.
   Give a problem an honest ~20–25 min before looking at a hint.
3. **Check** — run your code locally, then submit on LeetCode.
4. **Note (5 min)** — jot the pattern + what tripped you up using `templates/NOTES.md`.
   This is the step most people skip and it's the one that makes patterns stick.

> Rule of thumb: **understanding > count.** A problem you can re-derive next week beats
> five you copied. If you fall behind, use the weekly review day to catch up — don't rush ahead.

### Running a single file (no build tool needed)
```bash
javac 01-arrays-and-hashing/TwoSum.java
java  -cp 01-arrays-and-hashing TwoSum
```

---

## Big-O cheat sheet

| Notation   | Name         | Everyday example                                  |
|------------|--------------|---------------------------------------------------|
| O(1)       | constant     | array index, hash lookup                          |
| O(log n)   | logarithmic  | binary search                                     |
| O(n)       | linear       | one pass over an array                            |
| O(n log n) | linearithmic | good sorting (merge/quick/heap sort)              |
| O(n²)      | quadratic    | nested loop over the same array (brute-force pairs)|
| O(2ⁿ)      | exponential  | naive recursion over subsets                      |
| O(n!)      | factorial    | generating all permutations                       |

Goal on almost every problem: **beat the brute force by one class** (n² → n log n, or n² → n).
That jump is usually a hash map, two pointers, sorting, or a sliding window.

---

## Study method (why it's built this way)

- **One pattern at a time.** Topics are ordered so each builds on the last.
- **Spaced review.** Days 7, 14, 21 are review days: re-solve the 2 hardest problems of the
  week **from a blank file**. If you can't, that's the signal to slow down, not push forward.
- **Active recall over re-reading.** After a solution, close it and explain the idea out loud.
- **Two-attempt rule.** Stuck 25 min → read *one* hint, not the full solution. Stuck again →
  study the solution, then re-solve from scratch the same day.

---

## The 30-day schedule

Legend: **Topic** links to the folder; each problem links to LeetCode.

### Week 1 — Arrays, Hashing, Two Pointers, Sliding Window
| Day | Focus | Problems |
|----|-------|----------|
| 1 | Arrays, Big-O, hashing intro · [`01`](01-arrays-and-hashing/) | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/), [Valid Anagram](https://leetcode.com/problems/valid-anagram/), [Two Sum](https://leetcode.com/problems/two-sum/) |
| 2 | Hash maps · [`01`](01-arrays-and-hashing/) | [Group Anagrams](https://leetcode.com/problems/group-anagrams/), [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/), [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) |
| 3 | Arrays cont. · [`01`](01-arrays-and-hashing/) | [Valid Sudoku](https://leetcode.com/problems/valid-sudoku/), [Encode and Decode Strings](https://leetcode.com/problems/encode-and-decode-strings/), [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) |
| 4 | Two Pointers · [`02`](02-two-pointers/) | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/), [Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/), [3Sum](https://leetcode.com/problems/3sum/) |
| 5 | Two Pointers + Sliding Window intro · [`02`](02-two-pointers/) [`03`](03-sliding-window/) | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/), [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) |
| 6 | Sliding Window · [`03`](03-sliding-window/) | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/), [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) |
| 7 | **Review & catch-up** | Re-solve the 2 hardest problems of the week from a blank file. |

### Week 2 — Stack, Binary Search, Linked List
| Day | Focus | Problems |
|----|-------|----------|
| 8  | Stack · [`04`](04-stack/) | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/), [Min Stack](https://leetcode.com/problems/min-stack/), [Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) |
| 9  | Monotonic stack · [`04`](04-stack/) | [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/), [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) |
| 10 | Binary Search · [`05`](05-binary-search/) | [Binary Search](https://leetcode.com/problems/binary-search/), [Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) |
| 11 | Binary Search variants · [`05`](05-binary-search/) | [Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/), [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/), [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) |
| 12 | Linked List (dummy nodes) · [`06`](06-linked-list/) | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/), [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) |
| 13 | Fast/slow pointers · [`06`](06-linked-list/) | [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/), [Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/), [Reorder List](https://leetcode.com/problems/reorder-list/) |
| 14 | **Review & catch-up** | Re-solve the 2 hardest problems of the week from a blank file. |

### Week 3 — Recursion, Trees, Backtracking
| Day | Focus | Problems |
|----|-------|----------|
| 15 | Recursion basics + Trees intro · [`07`](07-trees/) | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) (as recursion), [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) |
| 16 | Tree DFS · [`07`](07-trees/) | [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/), [Same Tree](https://leetcode.com/problems/same-tree/), [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) |
| 17 | Tree DFS cont. · [`07`](07-trees/) | [Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/), [Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) |
| 18 | Tree BFS + BST · [`07`](07-trees/) | [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/), [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/), [Lowest Common Ancestor of a BST](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) |
| 19 | Backtracking · [`08`](08-backtracking/) | [Subsets](https://leetcode.com/problems/subsets/), [Combination Sum](https://leetcode.com/problems/combination-sum/) |
| 20 | Backtracking cont. · [`08`](08-backtracking/) | [Permutations](https://leetcode.com/problems/permutations/), [Word Search](https://leetcode.com/problems/word-search/) |
| 21 | **Review & catch-up** | Re-solve the 2 hardest problems of the week from a blank file. |

### Week 4 — Heaps, Graphs, DP, Bit Manipulation
| Day | Focus | Problems |
|----|-------|----------|
| 22 | Heap / PriorityQueue · [`09`](09-heap-priority-queue/) | [Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/), [Last Stone Weight](https://leetcode.com/problems/last-stone-weight/), [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) |
| 23 | Graph matrix DFS/BFS · [`10`](10-graphs/) | [Number of Islands](https://leetcode.com/problems/number-of-islands/), [Max Area of Island](https://leetcode.com/problems/max-area-of-island/) |
| 24 | Graph adjacency list · [`10`](10-graphs/) | [Clone Graph](https://leetcode.com/problems/clone-graph/), [Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) |
| 25 | Topological sort · [`10`](10-graphs/) | [Course Schedule](https://leetcode.com/problems/course-schedule/) |
| 26 | 1D DP · [`11`](11-dynamic-programming/) | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) (DP), [House Robber](https://leetcode.com/problems/house-robber/), [House Robber II](https://leetcode.com/problems/house-robber-ii/) |
| 27 | 1D DP cont. · [`11`](11-dynamic-programming/) | [Coin Change](https://leetcode.com/problems/coin-change/), [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) |
| 28 | 2D DP · [`11`](11-dynamic-programming/) | [Unique Paths](https://leetcode.com/problems/unique-paths/), [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) |
| 29 | Bit Manipulation · [`12`](12-bit-manipulation/) | [Single Number](https://leetcode.com/problems/single-number/), [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/), [Counting Bits](https://leetcode.com/problems/counting-bits/), [Missing Number](https://leetcode.com/problems/missing-number/) |
| 30 | **Mock assessment + retrospective** | Pick 3 problems from different topics, 30 min each, timed, no hints. Then read *After day 30* below. |

---

## Progress checklist

- [ ] Day 1 — Contains Duplicate · Valid Anagram · Two Sum
- [ ] Day 2 — Group Anagrams · Top K Frequent · Product Except Self
- [ ] Day 3 — Valid Sudoku · Encode/Decode Strings · Longest Consecutive Sequence
- [ ] Day 4 — Valid Palindrome · Two Sum II · 3Sum
- [ ] Day 5 — Container With Most Water · Best Time to Buy/Sell Stock
- [ ] Day 6 — Longest Substring w/o Repeating · Longest Repeating Char Replacement
- [ ] Day 7 — Review week 1
- [ ] Day 8 — Valid Parentheses · Min Stack · Eval RPN
- [ ] Day 9 — Generate Parentheses · Daily Temperatures
- [ ] Day 10 — Binary Search · Search a 2D Matrix
- [ ] Day 11 — Koko Eating Bananas · Find Min Rotated · Search Rotated
- [ ] Day 12 — Reverse Linked List · Merge Two Sorted Lists
- [ ] Day 13 — Linked List Cycle · Remove Nth Node · Reorder List
- [ ] Day 14 — Review week 2
- [ ] Day 15 — Climbing Stairs (recursion) · Invert Binary Tree
- [ ] Day 16 — Max Depth · Same Tree · Diameter
- [ ] Day 17 — Balanced Binary Tree · Subtree of Another Tree
- [ ] Day 18 — Level Order Traversal · Validate BST · LCA of BST
- [ ] Day 19 — Subsets · Combination Sum
- [ ] Day 20 — Permutations · Word Search
- [ ] Day 21 — Review week 3
- [ ] Day 22 — Kth Largest in Stream · Last Stone Weight · K Closest Points
- [ ] Day 23 — Number of Islands · Max Area of Island
- [ ] Day 24 — Clone Graph · Rotting Oranges
- [ ] Day 25 — Course Schedule
- [ ] Day 26 — Climbing Stairs (DP) · House Robber · House Robber II
- [ ] Day 27 — Coin Change · Longest Palindromic Substring
- [ ] Day 28 — Unique Paths · Longest Common Subsequence
- [ ] Day 29 — Single Number · Number of 1 Bits · Counting Bits · Missing Number
- [ ] Day 30 — Mock assessment + retrospective

---

## After day 30

You've now seen every core pattern. Keep the momentum:

1. **Finish the [NeetCode 150](https://neetcode.io/practice).** You've done ~half; grind the rest,
   plus the topics deferred here: **Tries, Advanced Graphs, Intervals, Greedy, Math & Geometry, 2-D DP extras**.
2. **Timed reps.** Do problems on a 25–35 min clock to build interview speed.
3. **Re-solve your starred problems** (the ones that needed a hint) until they're automatic.
4. **Explain out loud.** If you can teach the pattern, you own it.

Good luck — consistency beats intensity. Show up daily and the patterns will click. 🚀
