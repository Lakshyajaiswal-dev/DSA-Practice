class Solution {
    public long maxProduct(int[] nums) {
       Arrays.sort(nums);
       int n = nums.length;
       long opt1 = (long) nums[0]*nums[1]*100000L;
       long opt2 = (long)nums[n-2]*nums[n-1]*100000L;
       long opt3 =(long) nums[0]*nums[n-1]*-100000L;
       return Math.max(opt1, Math.max(opt2, opt3));
    }
}