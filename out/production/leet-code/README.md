# 12 · Bit Manipulation

**Day 29.** Work directly on the binary representation of integers. A small toolkit that shows
up in "find the unique number", counting, and space-saving tricks.

## Key ideas
- **XOR** `^`: `x ^ x = 0` and `x ^ 0 = x`. So XOR-ing every element cancels the pairs and
  leaves the single one (Single Number). Order doesn't matter.
- **AND** `&`, **OR** `|`, **shifts** `<<`/`>>`, and unsigned shift `>>>` for the sign bit.
- **`n & (n - 1)`** clears the lowest set bit — loop it to count set bits (Brian Kernighan).
- **`n & 1`** tests the last bit; **`n >> 1`** drops it. That's how you walk the bits.

## Java you need
```java
int bit   = n & 1;            // lowest bit
n = n >>> 1;                  // unsigned right shift (use for bit-counting)
n = n & (n - 1);              // drop lowest set bit
int count = Integer.bitCount(n);   // built-in popcount (know the manual way too)
```

## Problems
| Problem | Difficulty | Pattern |
|---------|-----------|---------|
| [Single Number](https://leetcode.com/problems/single-number/) | Easy | XOR cancels pairs |
| [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) | Easy | n & (n-1) loop |
| [Counting Bits](https://leetcode.com/problems/counting-bits/) | Easy | DP: bits[i] = bits[i>>1] + (i&1) |
| [Missing Number](https://leetcode.com/problems/missing-number/) | Easy | XOR indices vs values |
