class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int l=0;
        int maxlen=0;

        int cnt=0;
        for(int r=0;r<n;r++){
            if(nums[r]==0) cnt++;
            //nt len=r-l+1;

            while(cnt>k){
                if(nums[l]==0) cnt--;
                l++;
            }

            maxlen=Math.max(maxlen,r-l+1);
        }
        
        return maxlen;
    }
}