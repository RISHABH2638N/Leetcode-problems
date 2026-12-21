class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        for(int i=0; i<nums.length; i++){
            long a=Integer.MAX_VALUE;
            long b=Integer.MIN_VALUE;
            for(int j=i; j<nums.length; j++){
                a=Math.min(a, nums[j]);
                b=Math.max(b, nums[j]);
                sum+=(b-a);
            }
        }
        return sum;
    }
}