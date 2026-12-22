class Solution {
    public int minDeletion(String s, int k) {
       HashMap<Character , Integer> map = new HashMap<>();
       for(int i = 0;i<s.length();i++){
        map.put(s.charAt(i) , map.getOrDefault(s.charAt(i),0)+1);
       } 
       int [] count = new int[map.size()];
       int j = 0;
       for(int i : map.values()){
        count[j] = i;
        j++;
       }
       Arrays.sort(count);
       if(count.length<=k) return 0;
       int d = count.length-k;
       int ans = 0;
       for(int i = 0;i<d;i++){
        ans = ans + count[i];
       }
       return ans;
       
    }
}