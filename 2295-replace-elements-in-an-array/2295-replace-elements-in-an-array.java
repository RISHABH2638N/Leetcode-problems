class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int[] op : operations) {
            int o = op[0];
            int n = op[1];
            int index = map.get(o);
            map.remove(o);
            map.put(n, index);
            nums[index] = n;
        }

        return nums;
    }
}
