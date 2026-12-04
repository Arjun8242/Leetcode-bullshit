class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0;
        int cp=prices[0];
        int n=prices.length;

        for(int i=1;i<n;i++){
            if(prices[i]>cp){
                maxprofit=Math.max(maxprofit, prices[i]-cp);
            }
            else{
                cp=prices[i];
            }
        }
        return maxprofit;
    }
}