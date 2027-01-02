class Solution {
    public int secondHighest(String s) {
    TreeSet<Integer> set = new TreeSet<>(Collections.reverseOrder());
       
        for(char c:s.toCharArray()){
            if(c>=48 && c<=57){
               set.add(c-'0');
                
            }
           
        }
        int count = 0;

        for (int num : set) {
        count++;

        if (count == 2) {
        return num;
       }
           }

      return -1;
    
    }
}