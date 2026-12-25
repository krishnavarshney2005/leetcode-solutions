class Solution {
   
    
    public long subArrayRanges(int[] nums) {
       int n = nums.length;
         Stack<Integer> st=  new Stack<>();
         
         int[] leftmi = new int[n];
         int[]  rightmi = new int[n];
         for(int i = 0;i<n;i++){
            while(!st.isEmpty() && nums[st.peek()]>nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                leftmi[i]  = i+1;
            }
            else{
                leftmi[i] = i-st.peek();
            }
            st.push(i);
         }
         st.clear();
         for(int i = n-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]>= nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                rightmi[i] = n-i;
            }
            else{
                rightmi[i] = st.peek()-i;
            }
            st.push(i);
         }
         st.clear();
          int[] leftma = new int[n];
          int[] rightma = new int[n];

  
    for (int i = 0; i < n; i++) {
        while (!st.isEmpty() && nums[st.peek()] < nums[i]) {
            st.pop();
        }

        if (st.isEmpty()) {
            leftma[i] = i + 1;
        } else {
            leftma[i] = i - st.peek();
        }

        st.push(i);
    }

    st.clear();

     
    for (int i = n - 1; i >= 0; i--) {
        while (!st.isEmpty() && nums[st.peek()] <= nums[i]) {
            st.pop();
        }

        if (st.isEmpty()) {
            rightma[i] = n - i;
        } else {
            rightma[i] = st.peek() - i;
        }

        st.push(i);
    }
    long ans = 0;
    for(int i = 0;i<nums.length;i++){
        long mini =  (long) nums[i] * leftmi[i]*rightmi[i];
        long maxi =  (long) nums[i] * leftma[i]*rightma[i];
        ans = ans+ (maxi - mini);
    }
    return ans;

        
    }
}