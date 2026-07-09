# 04 · Stack

**Days 8–9.** Last-in-first-out. Perfect for matching pairs, undo-style processing, and
"next greater/smaller element" via a **monotonic stack**.

## Key ideas
- **Matching:** push opens, pop-and-check on closes (parentheses, RPN operands).
- **Monotonic stack:** keep the stack sorted (increasing or decreasing). When the new element
  breaks the order, pop — each pop resolves an answer (e.g. days until warmer). Each element
  is pushed/popped once → **O(n)**.
- Use `Deque` as your stack, **not** the legacy `Stack` class.

## Java you need
```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(x);
int top = stack.peek();
stack.pop();
boolean empty = stack.isEmpty();
```

## Problems
| Problem | Difficulty | Pattern |
|---------|-----------|---------|
| [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | match pairs |
| [Min Stack](https://leetcode.com/problems/min-stack/) | Medium | stack of (val, min) |
| [Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | Medium | operand stack |
| [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | backtracking + counts |
| [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) | Medium | monotonic stack |
