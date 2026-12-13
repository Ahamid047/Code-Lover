class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for(int i =0; i<n; i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                char temp = s.charAt(i-1);
                sb.append((char)(temp + (ch - '0')));
            }else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}