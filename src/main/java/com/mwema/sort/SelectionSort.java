package com.mwema.sort;

public class SelectionSort {
    public static void main(String[] args) {
        int[] nums = {2, 10, 34, 22, 4, 55, 20, 29, 12};
        int size = nums.length;
        int largest, min;
        int j,k;
        int temp;

        System.out.print("Original → ");
        for (j = 0; j < size; j++) {
            System.out.print(nums[j] + " ");
        }

//          TODO:REVERSE SELECTION SORT

//        for (int i = 0; i < size - 1; i++) {
//            largest = 0;
//            for (j = 0; j <= size - i - 1; j++) {
//                if (nums[j] > nums[largest]) {
//                    largest = j;
//                }
//            }
//
//
//            temp = nums[largest];
//            nums[largest] = nums[size - i - 1];
//            nums[size - i - 1] = temp;
//
//
//            System.out.println();
//            for (int num : nums) {
//                System.out.print(num + " ");
//            }
//        }

//        TODO:NORMAL SELECTION SORT

        System.out.println("Reverse selection sort: ");
        for (int i = 0; i < size; i++) {
            min = i;
            for (k = i + 1; k <= size - 1; k++) {
                if (nums[min] > nums[k]) {
                    min = k;
                }
            }
            temp = nums[min];
            nums[min] = nums[i];
            nums[i] = temp;

            System.out.println();
            for(int num: nums){
                System.out.print(num + " ");
            }
        }
    }
}
