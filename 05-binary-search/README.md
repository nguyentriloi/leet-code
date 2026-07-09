# 05 · Binary Search

**Days 10–11.** Halve the search space every step → **O(log n)**. Works on any sorted range,
and — crucially — on any **monotonic answer space** ("search on the answer").

## Key ideas
- Classic form on a sorted array: compare `nums[mid]` to target, discard half.
- **Off-by-one safety:** use `mid = left + (right - left) / 2` to avoid overflow; be deliberate
  about `left <= right` vs `left < right` and whether you do `right = mid` or `mid - 1`.
- **Search on the answer:** when you can ask a yes/no question that's monotonic (e.g. "can Koko
  finish at speed k?"), binary-search the smallest k that works.
- **Rotated arrays:** one half is always sorted — figure out which, then decide where target lies.

## Java you need
```java
int l = 0, r = nums.length - 1;
while (l <= r) {
    int mid = l + (r - l) / 2;
    if (nums[mid] == target) return mid;
    else if (nums[mid] < target) l = mid + 1;
    else r = mid - 1;
}
return -1;
```

## Problems
| Problem | Difficulty | Pattern |
|---------|-----------|---------|
| [Binary Search](https://leetcode.com/problems/binary-search/) | Easy | template |
| [Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | Medium | treat as flat sorted array |
| [Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | Medium | search on the answer |
| [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Medium | find the pivot |
| [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium | which half is sorted |
