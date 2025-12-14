package com.mwema.sort;

public class BubbleSort {

    public static void main(String[] args) {
        int[] nums = {2, 1, 34, 22, 4, 55, 20, 29, 12};
        int size = nums.length;
        int temp;
        System.out.print("Original → ");
        for (int m = 0; m <= size - 1; m++) {
            System.out.print(nums[m] + " ");
        }

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
            System.out.println();
            for (int num : nums) {
                System.out.print(num + " ");
            }
        }
    }
}
