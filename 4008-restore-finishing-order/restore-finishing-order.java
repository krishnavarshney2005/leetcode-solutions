class Solution {
    public int[] recoverOrder(int[] order, int[] friend) {
        int[] ans = new int[friend.length];
        HashMap<Integer , Integer> map =  new HashMap<>();
        for(int i = 0;i<friend.length;i++){
            map.put(i ,friend[i]);
        }
        int j = 0;
        for(int i = 0;i<order.length;i++){
            if(map.containsValue(order[i])){
                ans[j] = order[i];
                j++;
            }
        }
        return ans;
    }
}