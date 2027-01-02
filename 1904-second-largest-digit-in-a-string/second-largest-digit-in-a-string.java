class Solution {
    public int secondHighest(String s) {
        int x=-1;
        int y=-1;
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                int k=c-'0';
                if(k>x){
                    y=x;
                    x=k;
                }else if(k>y && k<x){
                    y=k;
                }
            }
        }
        return y;
    }
}