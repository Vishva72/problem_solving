class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>prefixMap = new HashMap<>();
        int sum=0;
        int numberOfSubarrays=0;
        prefixMap.put(0,1);
        for(int i=0;i<nums.length;i++){
          sum+=nums[i];
          
          int remaining = sum-k;

          if(prefixMap.containsKey(remaining)){
            numberOfSubarrays += prefixMap.get(remaining);
          }
         
            prefixMap.put(sum,prefixMap.getOrDefault(sum,0)+1);
          
        }
        return numberOfSubarrays;
   }
}