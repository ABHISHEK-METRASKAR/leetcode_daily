
class Solution {
    public int minimumOperations(int[][] grid) {
        int count = 0;

        int rows = grid.length;
        int cols = grid[0].length;

        for (int j = 0; j < cols; j++) {

            for (int i = 1; i < rows; i++) {

                if (grid[i][j] <= grid[i - 1][j]) {

                    int op = grid[i - 1][j] - grid[i][j] + 1;

                    grid[i][j] += op;

                    count += op;
                }
            }
        }

        return count;
    }
}
