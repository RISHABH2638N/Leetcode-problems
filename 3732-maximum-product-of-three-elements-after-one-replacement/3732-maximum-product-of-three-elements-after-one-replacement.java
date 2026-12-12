class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        long a1=nums[0],a2=nums[1];
        long b1=nums[n-2],b2=nums[n-1];
        long p1=a1*a2*100000;
        long p2=b1*b2*100000;
        long p3=-a1*b2*100000;
        long x=Math.max(p2, p3);
        return Math.max(p1, x);
    }
}