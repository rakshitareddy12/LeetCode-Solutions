class Solution {
    public int maximumWealth(int[][] accounts) 
    {
        if(accounts == null || accounts.length == 0)
        {
            return 0;
        }
        int max = 0;
        for(int i = 0; i < accounts.length; i++)
        {
            int sum = 0;
            for(int j = 0; j < accounts[i].length; j++)
            {
                sum = sum + accounts[i][j];
            }
            if(sum > max)
            {
                max = sum;
            }
        }
        return max;  
    }
}
