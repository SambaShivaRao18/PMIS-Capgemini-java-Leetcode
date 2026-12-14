class Solution {
    public int arrangeCoins(int n) {
        int count=0;

        int need=1;
        while(n>=need)
        {
            count++;

            n-=need;
            need+=1;
        }

        return count;
    }
}