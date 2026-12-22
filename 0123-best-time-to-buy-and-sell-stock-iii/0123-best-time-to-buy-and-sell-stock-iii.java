class Solution {
    public int maxProfit(int[] prices) {
        int[] rightprofit = new int[prices.length];
        int[] leftprofit = new int[prices.length]; 
        int minprice = prices[0];
        int maxprofit= 0;
        int totalprofit=0;

        for (int i = 0; i<prices.length;i++){
            if (prices[i]<minprice){
                minprice = prices[i];
            }

            int profit= prices[i]-minprice;

            if(profit>maxprofit){
                maxprofit=profit;   
            }
            leftprofit[i] = maxprofit;
        } 
        
        int maxprice = prices[prices.length -1];
        int maxprofitright = 0;
        totalprofit = leftprofit[prices.length-1];

        for(int i=prices.length-1;i>=0;i--){
            if(prices[i]>maxprice){
                maxprice = prices[i];
            }

            int profit= maxprice-prices[i];
            
            if(profit > maxprofitright){
                maxprofitright=profit;
            }
            rightprofit[i] = maxprofitright;
        }

        for (int i=0;i<prices.length-1;i++){
            int currentprofit = leftprofit[i] + rightprofit[i+1];

            if(currentprofit>totalprofit){
                totalprofit=currentprofit;
            }
        }
        return totalprofit;
    }
}