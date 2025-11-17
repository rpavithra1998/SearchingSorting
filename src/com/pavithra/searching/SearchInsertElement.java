package com.pavithra.searching;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class SearchInsertElement {
    public static void main(String[] args) {
        Solution2 sol = new Solution2();

        int[] nums = {1, 3, 5, 6};
        int target = 2;

        int result = sol.searchInsert(nums, target);

        System.out.println("Output: " + result);
    }
}


    class Solution2 {
        public int searchInsert(int[] nums, int target) {
            int start = 0;
            int end = nums.length - 1;
            while (start <= end) {
                int mid = start + (end - start) / 2;
                if (nums[mid] == target) {
                    return mid;
                } else if (target < nums[mid]) {
                    end = mid - 1;
                } else
                    start = mid + 1;
            }
            return start;
        }
    }
