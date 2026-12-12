class Solution {
    public long maxProduct(int[] nums) {
        long a=0,b=0;
        for(int i:nums){
            int x=Math.abs(i);
            if(b<x){
                if(a<x){
                    b=a;
                    a=x;
                }else b=x;
            }
            else if(a==x)b=x;
        }return a*b*100000l;
    }
}