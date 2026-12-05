class Solution {
    public String resultingString(String s){
        StringBuilder sb = new StringBuilder();
        for(char ch : s.toCharArray()){
            if(sb.length() != 0){
                int diff = Math.abs(ch-sb.charAt(sb.length()-1));
                if(diff == 1 | diff == 25){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(ch);

        }

        return sb.toString();
        
    }
}