class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();

        int l = 0;
        int r = k;

        long sum = 0;
        long maxsum = 0;

        for(int i = 0; i < k; i++) {
            sum += nums[i];
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        if(map.size() == k) maxsum = sum;

        while(r < nums.length) {

            sum -= nums[l];

            map.put(nums[l], map.get(nums[l]) - 1);

            if(map.get(nums[l]) == 0) {
                map.remove(nums[l]);
            }

            l++;

            map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);

            sum += nums[r];

            if(map.size() == k) {
                maxsum = Math.max(maxsum, sum);
            }

            r++;
        }

        return maxsum;
    }
}