class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        for (int j = 0; j < k; j++) {
            int[] ans = new int[n];
            for (int i = 0; i < n; i++) {
                int cnt =0;
                
                if (i > 0 && nums[i] > nums[i - 1]) {
                    cnt++;
                }
                if (i< n-1 &&  nums[i] <= nums[i + 1]) {
                    cnt--;
                }
                ans[i] = nums[i] + cnt;
            }
            nums = ans;
        }
        return nums;
    }
}