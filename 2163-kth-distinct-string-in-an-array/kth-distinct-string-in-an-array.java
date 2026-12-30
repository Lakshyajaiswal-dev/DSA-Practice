class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        int max=0;
        for(int i=0;i<=n-1;i++){
             int count=0;
            for(int j=0;j<=n-1;j++){
                if(arr[i].equals(arr[j])){
                    count++;
                }}
                if(count==1){
                    max++;
                }
                if(max==k){
                    return arr[i];
                }
        } 
        return "";
    }
}