class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        long[] arr = new long[shifts.length];
        int n = shifts.length-1;
        arr[n] = shifts[n];
        for(int i = n-1; i>=0; i--){
            arr[i] = shifts[i] + arr[i+1];
        }
        StringBuilder sb = new StringBuilder();
        int m = s.length();
        for(int i =0; i<m; i++){
            char ch = s.charAt(i);
            int temp = (int) (((ch-'a') + arr[i]) % 26);
            sb.append((char)('a' + temp));
        }
        return sb.toString();
    }
}