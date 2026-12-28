// Time Complexity : O(N * N!)
// Space Complexity : O(N) for recursive stack
// Did this code successfully run on Leetcode : Yes
// Any problem you faced while coding this : Initially, I was unsure why the visited array needed a size of n + 1
// and how to use it to track and backtrack selected numbers.

// Approach: Use backtracking to place each unused number at the current position
// if either divisibility condition is satisfied,
// and count all valid arrangements.

class Solution {
    int count = 0;
    public int countArrangement(int n) {
        boolean[] visited = new boolean[n+1];
        helper(n, 1, visited);
        return count;
    }
    private void helper(int n, int pivot, boolean[] visited){
        //base
        if(pivot > n){
            count++;
            return;
        }
        //logic

        for(int i = 1; i <= n; i++){
            if(!visited[i] && (pivot % i == 0 || i % pivot == 0)){
                //action
                visited[i] = true;
                //recursive
                helper(n, pivot+1, visited);
                //backtrack
                visited[i] = false;
            }
        }
    }
}