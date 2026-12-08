class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        if(n==1)return 0;
        long s=0;
        for(int i:nums)s+=i;

        long min=s,cs=0;
        int minI=0;

        for(int i=0;i<n;i++){
            cs+=nums[i];
            long pa=Math.round(cs/(i+1));
            long na=0;
            if(i<n-1)na=Math.round((s-cs)/(n-i-1));
            long d=Math.abs(pa-na);

            if(min>d){
                min=d;
                minI=i;
                
            }
        }return minI;
    }
}