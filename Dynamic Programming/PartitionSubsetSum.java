import java.util.*;
public class PartitionSubsetSum {
    public static boolean canPartition(int[] nums) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        // If total sum is odd, equal partition is impossible
        if (sum % 2 != 0) {
            return false;
        }
        int target = sum / 2;
        return isSubsetSum(nums, target);
    }
    public static boolean isSubsetSum(int[] arr, int target) {
        int n = arr.length;
        boolean[][] dp = new boolean[n][target + 1];
        // Base case: sum 0 is always possible
        for (int i = 0; i < n; i++) {
            dp[i][0] = true;
        }
        // Base case: using only the first element
        if (arr[0] <= target) {
            dp[0][arr[0]] = true;
        }
        // Fill DP table
        for (int i = 1; i < n; i++) {
            for (int targett = 1; targett <= target; targett++) {
                // Don't take current element
                boolean nottake = dp[i - 1][targett];
                // Take current element
                boolean take = false;
                if (arr[i] <= targett) {
                    take = dp[i - 1][targett - arr[i]];
                }
                dp[i][targett] = take | nottake;
            }
        }
        return dp[n - 1][target];
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        boolean answer = canPartition(nums);
        System.out.println("Can partition into two equal subsets: " + answer);
        sc.close();
    }
}