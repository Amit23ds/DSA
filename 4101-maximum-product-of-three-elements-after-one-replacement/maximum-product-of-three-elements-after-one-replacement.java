class Solution {
    public long maxProduct(int[] nums) {
        long fmax=0;
        long smax=0;

        for(int it:nums){
            long x=Math.abs((long)it);
            if(x>fmax){
                smax=fmax;
                fmax=x;
            }
            else if(x>smax){
                smax=x;
            }
        }
        return fmax*smax*100000L;
    }
}