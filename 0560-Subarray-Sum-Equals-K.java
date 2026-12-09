https://leetcode.com/problems/subarray-sum-equals-k/description/


class Solution {
    public int subarraySum(int[] nums, int k) {

        if(nums.length == 1){
            if(nums[0] == k){
                return 1;
            }

            return 0;
        }

        Map<Integer, Integer> prefixMap = new HashMap<>();

        prefixMap.put(0,1); //default case for 0 sum

        int i = 0;
        int sum = 0;
        int count = 0;
        while(i < nums.length){

            sum+=nums[i++];

            int prefixSum = sum - k;

            if(prefixMap.containsKey(prefixSum)){
                count+=prefixMap.get(prefixSum);
            }


            if(!prefixMap.containsKey(sum)){
                prefixMap.put(sum, 0);
            }    

            prefixMap.put(sum, prefixMap.get(sum) + 1);
        }

        return count;
        
    }
}
