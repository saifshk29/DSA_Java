package Arrays;

public class BuyandSellStocks {

    public static int MaxProfit(int prices[]){
        //we need current price/selling price - prices[i] , buyPrice , maxProfit , profit
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        //we need to check if the buyPrice is smaller than the current price then buy it , and later sell
        for(int i=0;i<prices.length;i++){
            int sellPrice = prices[i];
            if(buyPrice < sellPrice){
                int profit = sellPrice - buyPrice;
                maxProfit = Math.max(profit,maxProfit);
            }else{
                buyPrice = prices[i];
            }
        }

        return maxProfit;
    }

    public static void main(String args[]){
        int prices[] = {7,1,5,3,6,4};
        int maxProfit = MaxProfit(prices);
        System.out.println("The max profit from this stock is: "+maxProfit);
    }
}
