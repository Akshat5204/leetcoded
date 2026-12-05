class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            int len = sb.length();
            if(len>0){
                int dif = Math.abs(sb.charAt(len-1)-c);
                if(dif==1||dif==25){
                    sb.setLength(len-1);
                    continue;
                }
            }

            sb.append(c);
        }

        return sb.toString();
    }
}