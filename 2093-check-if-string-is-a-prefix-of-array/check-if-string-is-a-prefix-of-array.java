class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=s.length();
        int i=0;
        for(String x:words){
            for(char c:x.toCharArray()){
                if(i<n && c==s.charAt(i)){
                    i++;
                }else{
                    return false;
                }
            }
            if(i==n) return true;
        }
        return false;
    }
}