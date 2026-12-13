class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer>hashMap = new HashMap<>();
        int left = 0;
        int longestLength=0;
        for(int right =0 ; right < s.length();right++){
            Character currChar = s.charAt(right);
            if(hashMap.containsKey(currChar)){
                left = Math.max(left,hashMap.get(currChar)+1);
            }
            hashMap.put(currChar, right);
            longestLength = Math.max(longestLength,right - left + 1);
        }
        return longestLength;
    }
}