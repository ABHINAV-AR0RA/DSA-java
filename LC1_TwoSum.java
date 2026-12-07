//1. Two Sum

// You are given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

// You may assume that each input would have exactly one solution, and you may not use the same element twice.

// You can return the answer in any order.

 

// Example 1:

// Input: nums = [2,7,11,15], target = 9

// Output: [0,1]

// Explanation:

// The sum of nums[0] and nums[1] is 2 + 7 = 9, which equals the target. Therefore, the indices [0, 1] are returned.

import java.util.HashMap;

public class LC1_TwoSum {
    public int[] twoSum(int[] nums, int target) {
        int ans[] = new int[2];
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int complement = target - nums[i];
            if(map.containsKey(complement)){
                ans[0]=map.get(complement);
                ans[1]=i;
                return ans;
            }
            map.put(nums[i],i);
        }
        return new int[]{};
    }
}

/*
NOTES

1) make sure to take the complement in order to search the right number in the HashMap.
*/
