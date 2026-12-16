class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int m = p.length();
        int n = s.length();
        if(m>n) return new ArrayList<>();
        int[] sa =  new int[26];
        int [] pa  = new int[26];
        for(int  i = 0;i<m;i++){
            sa[s.charAt(i)-'a']++;
            pa[p.charAt(i)-'a']++;
        }
        if(Arrays.equals(sa,pa)) ans.add(0);
        for(int i = 1;i<=n-m;i++){
            int prev = s.charAt(i-1)-'a';
            int next = s.charAt(i+m-1)-'a';
            sa[prev]--;
            sa[next]++;
            if(Arrays.equals(sa,pa)){
                ans.add(i);
            }
        }
        return ans;
           
    }
}