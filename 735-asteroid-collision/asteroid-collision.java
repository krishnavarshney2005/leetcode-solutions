class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        int n = asteroids.length;
        int i = 0;
        while(i<n){
            if( asteroids[i]>0){
                st.push(asteroids[i]);
                i++;
                
                
            }
          else  if(asteroids[i]<0){
            
            if(!st.isEmpty()&& st.peek()<0){
                st.push(asteroids[i]);
                i++;
            }
            else {
                while(!st.isEmpty() &&st.peek()>0&& st.peek()<Math.abs(asteroids[i])){
                  
                   st.pop();
                }
               if (!st.isEmpty() && st.peek() == Math.abs(asteroids[i])) {
                        st.pop();
                       i++; 
                    }
                 else if (st.isEmpty() || st.peek() < 0) {
                        st.push(asteroids[i]);
                        i++;
                    }
                else{
                    i++;
                }
            }
            }

        }
        int size = st.size();
        int[] ans = new int[size];
        for(int j = size-1;j>=0;j--){
            ans[j] = st.peek();
            st.pop();
        }
        return ans;
        
    }
}