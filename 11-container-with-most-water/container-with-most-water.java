class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length-1;
        int maxArea = 0;

        while(left < right){
            int height1 = Math.min(height[left],height[right]);
            int width = right - left;
            int area = height1 * width;
            maxArea = Math.max(area,maxArea);
            if(height[left] < height[right]){
                left++;
            }else if(height[right] < height[left]){
                right--;
            }else{
                left++;
                right--;
            }
        }
        return maxArea;

    }
}