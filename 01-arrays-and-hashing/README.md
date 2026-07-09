# 01 · Arrays & Hashing

**Days 1–3.** The foundation of everything. Most speedups in this course come from trading
time for space with a **hash map** or **hash set**.

## Key ideas
- **Array** = contiguous memory, O(1) index access, O(n) search/insert-in-middle.
- **Hash set** (`HashSet`) → O(1) "have I seen this?" Use it to detect duplicates.
- **Hash map** (`HashMap`) → O(1) "what value goes with this key?" Use it for counts,
  index lookups, grouping.
- The classic move: a **nested loop is O(n²)**; a hash map usually collapses it to **O(n)**
  by remembering what you've already seen.

## Java you need
```java
Map<Integer, Integer> count = new HashMap<>();
count.put(k, count.getOrDefault(k, 0) + 1);   // frequency counting
Set<Integer> seen = new HashSet<>();
seen.add(x); seen.contains(x);
int[] a = new int[n];                          // fixed-size array
List<Integer> list = new ArrayList<>();        // dynamic array
```

## Problems
| Problem | Difficulty | Pattern |
|---------|-----------|---------|
| [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | hash set |
| [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | frequency count |
| [Two Sum](https://leetcode.com/problems/two-sum/) | Easy | hash map (value → index) |
| [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | hash map with sorted/count key |
| [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | count + bucket sort |
| [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | prefix/suffix products |
| [Valid Sudoku](https://leetcode.com/problems/valid-sudoku/) | Medium | hash sets per row/col/box |
| [Encode and Decode Strings](https://leetcode.com/problems/encode-and-decode-strings/) | Medium | length-prefix encoding |
| [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | hash set + sequence starts |
