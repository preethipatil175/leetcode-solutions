// Find all valid combinations of k numbers that sum up to n such that the following conditions are true:

// Only numbers 1 through 9 are used.
// Each number is used at most once.
// Return a list of all possible valid combinations. The list must not contain the same combination twice, and the combinations may be returned in any order.

 

// Example 1:
// Input: k = 3, n = 7
// Output: [[1,2,4]]
// Explanation:
// 1 + 2 + 4 = 7
// There are no other valid combinations.

// Example 2:
// Input: k = 3, n = 9
// Output: [[1,2,6],[1,3,5],[2,3,4]]
// Explanation:
// 1 + 2 + 6 = 9
// 1 + 3 + 5 = 9
// 2 + 3 + 4 = 9
// There are no other valid combinations.

// Example 3:
// Input: k = 4, n = 1
// Output: []
// Explanation: There are no valid combinations.
// Using 4 different numbers in the range [1,9], the smallest sum we can get is 1+2+3+4 = 10 and since 10 > 1, there are no valid combination.

import java.util.ArrayList;

class Solution {
    public void backtrack(ArrayList<ArrayList<Integer>> res,ArrayList<Integer> curr,int start,int sum,int n,int k){
        if(curr.size()==k && sum==n){
            res.add(new ArrayList<>(curr));
            return;
        }
        for(int i=start;i<=9;i++){
            curr.add(i);
            backtrack(res,curr,i+1,sum+i,n,k);
            curr.remove(curr.size()-1);
        }
    }
    public ArrayList<ArrayList<Integer>> combinationSum3(int k, int n) {
        ArrayList<ArrayList<Integer>> res=new ArrayList<>();
        ArrayList<Integer> curr=new ArrayList<>();
        backtrack(res,curr,1,0,n,k);
        return res;
    }
}