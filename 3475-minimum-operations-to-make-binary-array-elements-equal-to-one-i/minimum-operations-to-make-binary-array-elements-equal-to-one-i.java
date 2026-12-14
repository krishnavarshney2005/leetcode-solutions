class Solution {
    public int minOperations(int[] nums) {
        int ans = 0;
        for(int i = 0;i<nums.length-2;i++){
            if(nums[i]==1) continue;
           if(nums[i]==0){
            ans++;
            nums[i] = 1;
            if(nums[i+1]==0) nums[i+1]=1;
            else nums[i+1]=0;
            if(nums[i+2]==0) nums[i+2] = 1;
            else nums[i+2]=0;
           }
        }
        if(nums[nums.length-1]==0 ||  nums[nums.length-2]==0) return -1;
        return ans;
    }
}