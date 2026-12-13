class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = maxWeight(weights);
        int high = maxPossibleWeightOfShipment(weights);
        int ans = -1;
        while(low <= high){
            int mid = low +(high - low)/2;
            if(isPossible(weights,days,mid)){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return ans;
    }
    public int maxWeight(int[]weight){
        int max = Integer.MIN_VALUE;
        for(int i=0;i<weight.length;i++){
            max = Math.max(max, weight[i]);
        }
        return max;
    }
    public boolean isPossible(int[]weights,int days,int capacity){
        int shipment = 0;
        int currentDay = 1;
        for(int i=0;i<weights.length;i++){
            if((shipment+weights[i]) > capacity){
                shipment = weights[i];
                currentDay++;
                if(currentDay > days){
                    return false;
                }
            }else{
                shipment+=weights[i];
            }
        }
        return true;
    }
    public int maxPossibleWeightOfShipment(int[]weights){
        int maxWeight =0;
        for(int i=0;i<weights.length;i++){
            maxWeight += weights[i];
        }
        return maxWeight;
    }
}