class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums.length == 0){
            return 0;
        }

        HashSet<Integer> set = new HashSet<>();

        for(int num : nums){
            set.add(num);
        }

        int longest = 1;

        for(int num : set){

            if(num == Integer.MIN_VALUE || !set.contains(num - 1)){

                int count = 1;
                int x = num;

                while(x != Integer.MAX_VALUE && set.contains(x + 1)){
                    count++;
                    x++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}