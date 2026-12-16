class Solution {
    public int commonFactors(int a, int b) {
        int n =0;
        if(a>b){
            n=a;
        }
        else{
            n=b;
        }
        int count=0;
        for(int i=2; i<=n;i++){
            if(a%i==0&&b%i==0){
                count++;
            }
        }
        
        return count+1;
    }
}