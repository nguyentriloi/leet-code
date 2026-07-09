# 09 · Heap / Priority Queue

**Day 22.** A heap always hands you the smallest (or largest) element in O(log n). Reach for it
whenever a problem says "**k-th largest/smallest**", "**top k**", or "repeatedly take the extreme".

## Key ideas
- A **min-heap** keeps the smallest at the top; a **max-heap** the largest. `peek` is O(1),
  `add`/`poll` are O(log n).
- **Top-k trick:** keep a min-heap of size k. If it grows past k, poll the smallest. What's left
  are the k largest — in **O(n log k)** instead of sorting everything.
- **Heapify** an array into a heap in O(n) by passing a collection to the constructor.

## Java you need
```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();               // min by default
PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a); // max
minHeap.offer(x);
int top = minHeap.peek();
minHeap.poll();
// custom objects, e.g. points by distance:
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
```

## Problems
| Problem | Difficulty | Pattern |
|---------|-----------|---------|
| [Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) | Easy | min-heap of size k |
| [Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) | Easy | max-heap, repeated smash |
| [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | Medium | heap by distance |
