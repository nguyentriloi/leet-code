# 08 · Backtracking

**Days 19–20.** Systematically explore all candidates: **choose → recurse → un-choose**. The
engine behind subsets, combinations, permutations, and grid/word search.

## Key ideas
- Think of a **decision tree**: at each node you make a choice, recurse deeper, then **undo**
  the choice before trying the next one (that "undo" is the backtrack).
- **Prune** branches that can't lead to a valid answer (e.g. sum already too big) to cut work.
- Standard shape: a `void backtrack(state, path, result)` that copies `path` into `result` at
  base cases and iterates over choices otherwise.
- Complexity is usually exponential (2ⁿ, n!) — that's expected for "generate all" problems.

## Java you need
```java
void backtrack(int start, List<Integer> path, List<List<Integer>> res) {
    res.add(new ArrayList<>(path));            // record (copy!) current state
    for (int i = start; i < nums.length; i++) {
        path.add(nums[i]);                     // choose
        backtrack(i + 1, path, res);           // recurse
        path.remove(path.size() - 1);          // un-choose (backtrack)
    }
}
```

## Problems
| Problem | Difficulty | Pattern |
|---------|-----------|---------|
| [Subsets](https://leetcode.com/problems/subsets/) | Medium | include/exclude each element |
| [Combination Sum](https://leetcode.com/problems/combination-sum/) | Medium | reuse allowed, prune on sum |
| [Permutations](https://leetcode.com/problems/permutations/) | Medium | used[] tracking |
| [Word Search](https://leetcode.com/problems/word-search/) | Medium | DFS on grid + visited |
