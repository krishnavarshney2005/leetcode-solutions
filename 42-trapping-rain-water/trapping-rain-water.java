class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] premax = new int[n];
        int[] suffmax = new int[n];
        premax[0] = height[0];
        for(int i = 1;i<n;i++){
            premax[i] = Math.max(height[i],premax[i-1]);
        }
        suffmax[n-1] = height[n-1];
        for(int i = n-2;i>=0;i--){
            suffmax[i] = Math.max(height[i] , suffmax[i+1]);
        }
        int ans = 0;
        for(int i = 0;i<n;i++){
            int leftmax = premax[i];
            int rightmax = suffmax[i];
            if(height[i]<leftmax && height[i]<rightmax){
               ans = ans+ Math.min(leftmax , rightmax) - height[i];
            }
        }
        return ans;
    }
}