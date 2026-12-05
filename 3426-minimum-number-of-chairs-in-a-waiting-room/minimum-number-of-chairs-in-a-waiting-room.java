class Solution {
    public int minimumChairs(String s) {
       int count=0;
       int maxM =0;
       for(int i=0; i<s.length(); i++){
        if(s.charAt(i)=='E'){
            count++;
            maxM = Math.max(maxM, count);
        } 
        else{
            count--;
        }
       } 
       return maxM;
    }
}