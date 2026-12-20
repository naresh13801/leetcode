class Solution {
    public int maxProfit(int[] prices) {
        int minPrice=Integer.MAX_VALUE;
        int maxProfite=0;
        for(int i=0; i<prices.length;i++){
            if(prices[i]<minPrice){
                minPrice=prices[i];
            }
            int profite=prices[i]-minPrice;
            maxProfite=Math.max(maxProfite,profite);
            
        }
        return maxProfite;
    }
}