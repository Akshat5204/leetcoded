class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for(String w:words){
            sb.append(w);
            if(s.equals(sb.toString())&&s.length()==sb.toString().length()){
                return true;
            }
        }
        return false;

    }
}