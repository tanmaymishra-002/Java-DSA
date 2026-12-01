import java.util.*;
public class merge_twoDArray {
    public static int[][] mergeArrays(int[][] nums1, int[][] nums2) {

        int n = nums1.length;
        int m = nums2.length;

        List<int[]> ans = new ArrayList<>();

        int i = 0, j = 0;
        while (i < n && j < m) {
            if (nums1[i][0] == nums2[j][0]) {
                ans.add(new int[]{
                    nums1[i][0],
                    nums1[i][1] + nums2[j][1]
                });
                i++;
                j++;
            }
            else if (nums1[i][0] < nums2[j][0]) {
                ans.add(nums1[i]);
                i++;
            }
            else {
                ans.add(nums2[j]);
                j++;
            }
        }
        while (i < n) {
            ans.add(nums1[i]);
            i++;
        }
        while (j < m) {
            ans.add(nums2[j]);
            j++;
        }
        return ans.toArray(new int[ans.size()][]);
    }
    public static void main(String[] args) {
        int[][] nums1 = {
            {1, 2},
            {2, 3},
            {4, 5}
        };
        int[][] nums2 = {
            {1, 4},
            {3, 2},
            {4, 1}
        };
        int[][] result = mergeArrays(nums1, nums2);
        System.out.println("Merged Array:");
        for (int[] arr : result) {
            System.out.println(Arrays.toString(arr));
        }
    }
}
