// Day 13: Number of Islands
// Topic: Graphs / DFS
//
// Problem: Given an m x n grid of '1's (land) and '0's (water),
// count the islands. An island is land connected horizontally
// or vertically (not diagonally), surrounded by water.
//
// Example:  1 1 0 0 0
//           1 1 0 0 0
//           0 0 1 0 0      -> 3 islands
//           0 0 0 1 1
//
// Approach (DFS flood fill):
// Scan every cell. When an unvisited '1' is found, that is a
// new island - count it, then DFS from it in 4 directions,
// sinking every connected '1' to '0' so it is never counted
// again. Each cell is visited at most once, so the scan stays
// linear even though DFS does the exploring.
//
// Time Complexity: O(m * n) - every cell is checked once.
// Space Complexity: O(m * n) worst case for the recursion
// stack if the whole grid is one island.
public class NumberOfIslands {

    public static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }
        int islands = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == '1') {
                    islands++;
                    sink(grid, r, c);
                }
            }
        }
        return islands;
    }

    // Flood fill: turn this land cell and all connected land
    // into water, so the island is counted exactly once.
    private static void sink(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length
                || grid[r][c] != '1') {
            return;
        }
        grid[r][c] = '0';
        sink(grid, r + 1, c); // down
        sink(grid, r - 1, c); // up
        sink(grid, r, c + 1); // right
        sink(grid, r, c - 1); // left
    }

    public static void main(String[] args) {
        char[][] grid1 = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        System.out.println(numIslands(grid1)); // 3

        char[][] grid2 = {
            {'1', '1', '1'},
            {'0', '1', '0'},
            {'1', '1', '1'}
        };
        System.out.println(numIslands(grid2)); // 1

        char[][] grid3 = {
            {'0', '0'},
            {'0', '0'}
        };
        System.out.println(numIslands(grid3)); // 0
    }
}
