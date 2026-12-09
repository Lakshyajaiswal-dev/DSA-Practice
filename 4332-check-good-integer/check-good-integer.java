class Solution {
    public boolean checkGoodInteger(int n) {
        int sum=0;
        int sqsum=0;
        while(n>0){
            int m=n%10;
            sum=sum+m;
            sqsum=sqsum+m*m;
            n=n/10;
        }
        return sqsum-sum>=50;
    }
}