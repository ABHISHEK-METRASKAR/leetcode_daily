
import java.util.Arrays;

class Solution {

    int[] dp;

    int helper(int n, int[] costs) {

        if (n == 0) {
            return 0;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        int one = helper(n - 1, costs)
                + costs[n - 1] + 1 * 1;

        int two = Integer.MAX_VALUE;
        int three = Integer.MAX_VALUE;

        if (n >= 2) {
            two = helper(n - 2, costs)
                    + costs[n - 1] + 2 * 2;
        }

        if (n >= 3) {
            three = helper(n - 3, costs)
                    + costs[n - 1] + 3 * 3;
        }

        return dp[n] = Math.min(one, Math.min(two, three));
    }

    public int climbStairs(int n, int[] costs) {

        dp = new int[n + 1];
        Arrays.fill(dp, -1);

        return helper(n, costs);
    }
}
