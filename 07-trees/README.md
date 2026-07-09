# 07 · Trees (with a Recursion warm-up)

**Days 15–18.** Trees are where recursion clicks. Almost every tree problem is: "solve it for
the children, then combine." Start Day 15 with plain recursion (Climbing Stairs) to warm up.

## Key ideas
- **Recursion mindset:** define the base case (usually `node == null`), assume the recursive
  call is correct for the subtrees, and combine their results.
- **DFS** (depth-first): recursion or a stack. Great for depth, diameter, path sums, validation.
- **BFS** (breadth-first / level order): a **queue**, process one level at a time.
- **BST property:** left subtree < node < right subtree. This makes search/insert O(h) and lets
  you validate with a `(min, max)` range passed down.

## Java you need
```java
class TreeNode { int val; TreeNode left, right; }

// DFS
int depth(TreeNode n) {
    if (n == null) return 0;
    return 1 + Math.max(depth(n.left), depth(n.right));
}

// BFS
Queue<TreeNode> q = new LinkedList<>();
q.offer(root);
while (!q.isEmpty()) {
    int size = q.size();                       // one level
    for (int i = 0; i < size; i++) { TreeNode n = q.poll(); /* ... */ }
}
```

## Problems
| Problem | Difficulty | Pattern |
|---------|-----------|---------|
| [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | DFS swap |
| [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | DFS combine |
| [Same Tree](https://leetcode.com/problems/same-tree/) | Easy | parallel DFS |
| [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | Easy | DFS returning height |
| [Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | height + balance check |
| [Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/) | Easy | DFS + sameTree |
| [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | Medium | BFS by level |
| [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | min/max range |
| [Lowest Common Ancestor of a BST](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Medium | BST split point |
