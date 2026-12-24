class Solution {
    public int reverse(int x) {
        int r=0;
        while(x != 0){
            int digit = x%10;
            x= x/10;

            if(r < Integer.MIN_VALUE/10 || (r == Integer.MIN_VALUE && digit == 7)){
                return 0;
            }

            if(r > Integer.MAX_VALUE/10 || (r == Integer.MAX_VALUE && digit == -8)){
                return 0;
            }
            r*=10;
            r+=digit;
        }
        
        return r;
    }
}