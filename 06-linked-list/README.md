# 06 · Linked List

**Days 12–13.** Nodes linked by pointers. No random access, but O(1) insert/remove once you
hold the node. Master two tricks: the **dummy head** and **fast/slow pointers**.

## Key ideas
- **Dummy head node:** allocate a fake node before `head` so insert/delete at the front needs
  no special case. Return `dummy.next`.
- **Reversal:** carry three pointers — `prev`, `curr`, `next` — and flip links one at a time.
- **Fast/slow (Floyd):** slow moves 1, fast moves 2. Fast reaching the end → slow is the middle;
  fast meeting slow → there's a cycle.
- Draw the pointers on paper. Every off-by-one bug here is a mis-ordered assignment.

## Java you need
```java
class ListNode { int val; ListNode next; ListNode(int v){ val = v; } }

ListNode dummy = new ListNode(0);
dummy.next = head;
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
```

## Problems
| Problem | Difficulty | Pattern |
|---------|-----------|---------|
| [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Easy | prev/curr/next |
| [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | dummy head |
| [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Easy | fast/slow |
| [Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | Medium | two pointers, n apart |
| [Reorder List](https://leetcode.com/problems/reorder-list/) | Medium | find mid + reverse + merge |
