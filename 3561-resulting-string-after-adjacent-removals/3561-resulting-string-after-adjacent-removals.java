class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for(char ch : s.toCharArray()){
            if(sb.length() > 0){
                int val = Math.abs(sb.charAt(sb.length()-1) - ch);
                if(val == 1 || val == 25){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}