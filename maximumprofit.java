package problems;

public class maximumprofit {
	
	public static int sellprice(int[] prices){
		int buy=prices[0];
		int profit=0;
		int max=0;
		
		for(int i=1;i<prices.length;i++) {
			if(prices[i]<buy) {
				buy=prices[i];
			}
			else {
				profit=prices[i]-buy;
			}
			max=Math.max(max, profit);
		}
		return max;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] prices=new int[] {7,1,5,3,6,4};
		System.out.println(sellprice(prices));

	}

}
