class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        for(int i=0;i<nums.length;i++){
            long lar = nums[i];
            long sma = nums[i];
            for(int j=i+1;j<nums.length;j++){
                sma = Math.min(sma,nums[j]);
                lar = Math.max(lar,nums[j]);
                sum+=(lar-sma);
            }
        }


        return sum;
    }
}