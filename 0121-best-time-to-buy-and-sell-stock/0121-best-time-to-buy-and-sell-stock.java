class Solution {
    public int maxProfit(int[] prices) {
        int p=0;
        int buy=prices[0];

        for(int i=1;i<prices.length;i++){
            if(buy>prices[i]){
                buy=prices[i];
            }
            else if(p<prices[i]-buy){
                p=prices[i]-buy;
            }
        }
        return p;
    }
}