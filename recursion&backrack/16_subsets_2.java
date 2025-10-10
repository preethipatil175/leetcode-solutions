// Given an integer array nums that may contain duplicates, return all possible subsets (the power set).

// The solution set must not contain duplicate subsets. Return the solution in any order.


// Example 1:
// Input: nums = [1,2,2]
// Output: [[],[1],[1,2],[1,2,2],[2],[2,2]]

// Example 2:
// Input: nums = [0]
// Output: [[],[0]]

import java.util.ArrayList;
import java.util.Arrays;

class Solution {
    public void backtrack(ArrayList<ArrayList<Integer>> res,ArrayList<Integer> curr,int[] nums,int start){
        res.add(new ArrayList<>(curr));

        for(int i=start;i<nums.length;i++){
            if(i>start && nums[i]==nums[i-1]) continue;

            curr.add(nums[i]);
            backtrack(res,curr,nums,i+1);
            curr.remove(curr.size()-1);
        }
    }
    public ArrayList<ArrayList<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        ArrayList<ArrayList<Integer>> res=new ArrayList<>();
        ArrayList<Integer> curr=new ArrayList<>();
        backtrack(res,curr,nums,0);
        return res;
    }
}