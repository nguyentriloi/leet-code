# 10 · Graphs

**Days 23–25.** Nodes connected by edges. Two representations (grid/matrix and adjacency list),
two traversals (DFS and BFS), and one big idea for scheduling: **topological sort**.

## Key ideas
- **Grid = graph.** Each cell is a node; neighbors are up/down/left/right. Islands and area
  problems are just DFS/BFS flood fill — mark visited so you don't loop forever.
- **Adjacency list** for general graphs: `Map<Integer, List<Integer>>` or `List<Integer>[]`.
- **BFS = shortest path** in an unweighted graph (and "spread over time" problems like rotting
  oranges — multi-source BFS from all rotten cells at once).
- **Topological sort / cycle detection:** for prerequisites, either Kahn's algorithm (in-degrees
  + queue) or DFS with a `visiting`/`visited` state to catch cycles.

## Java you need
```java
int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
boolean[][] visited = new boolean[rows][cols];

void dfs(int r, int c, char[][] grid) {
    if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length
        || visited[r][c] || grid[r][c] == '0') return;
    visited[r][c] = true;
    for (int[] d : dirs) dfs(r + d[0], c + d[1], grid);
}

Map<Integer, List<Integer>> adj = new HashMap<>();
Queue<Integer> q = new LinkedList<>();          // BFS frontier
```

## Problems
| Problem | Difficulty | Pattern |
|---------|-----------|---------|
| [Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | grid DFS/BFS flood fill |
| [Max Area of Island](https://leetcode.com/problems/max-area-of-island/) | Medium | DFS returning area |
| [Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | DFS/BFS + old→new map |
| [Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | multi-source BFS |
| [Course Schedule](https://leetcode.com/problems/course-schedule/) | Medium | topological sort / cycle detect |
