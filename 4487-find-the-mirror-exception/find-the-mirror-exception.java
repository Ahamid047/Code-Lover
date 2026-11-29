class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int n = nums.length;
        if(n == 1 && nums[0] < 10)return -1;
        for(int num : nums){
            set.add(num);
        }
        for(int i =0; i<n; i++){
            if(!set.contains(reverse(nums[i]))){
                return nums[i];
            }
        }
        return -1;
    }
    private int reverse(int m){
        int temp = 0;
        int num = 0;
        while(m > 0){
            temp = m%10;
            num = num*10 + temp;
            m /= 10;
        }
        return num;
    }
}