package com.mwema;


import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5, 19,12};
        int target = 12;
        int result = linearSearch(nums,target);
        int result2 = binarySearch(Arrays.stream(nums).sorted().toArray(), 0, (nums.length)-1, target);

        if( result == -1){
            System.out.println("Element not found");
        }else{
            System.out.println("Element found at index "+result);
        }

        if( result == -1){
            System.out.println("Element not found");
        }else{
            System.out.println("Element found at index "+result2);
        }

    }
    public static int linearSearch(int[] nums, int target){
        if(nums.length == 0){
            return -1;
        }
        for(int i = 0; i< nums.length; i++){
            if(nums[i] == target){
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(int[] nums, int low, int high, int target){
        if(low > high){
            return -1;
        }
        int mid = low + (high - low)/2;

        if(nums[mid] == target){
            return mid;
        }
        if(target > nums[mid]){
            return binarySearch(nums,mid + 1, high, target);
        }else if(target< nums[mid]){
            return binarySearch(nums, low, mid -1,target);
        }
        return -1;
    }
}