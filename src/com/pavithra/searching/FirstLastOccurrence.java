package com.pavithra.searching;

import java.util.Arrays;

public class FirstLastOccurrence {
    public static void main(String[] args) {
        Solution1 sol = new Solution1();

        int[] nums = {5,7,7,8,8,10};
        int target = 8;
int[] res =new int[2];
        res = sol.searchRange(nums, target);

        System.out.println("Output: " + Arrays.toString(res));
    }
}

class Solution1 {
    public int[] searchRange(int[] nums, int target) {

        if (nums == null || nums.length == 0) {
            return new int[] { -1, -1 };
        }
        int first = firstOccurence(nums, target);
        int last = lastOccurence(nums, target);
        return new int[] { first, last };
    }

    public static int firstOccurence(int[] nums, int ele) {
        int start = 0;
        int end = nums.length - 1;

        int res = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == ele) {
                res = mid;
                end = mid - 1;
            } else if (ele < nums[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return res;
    }

    public static int lastOccurence(int[] nums, int ele) {
        int start = 0;
        int end = nums.length - 1;

        int res = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == ele) {
                res = mid;
                start = mid + 1;
            } else if (ele < nums[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return res;

    }
}
