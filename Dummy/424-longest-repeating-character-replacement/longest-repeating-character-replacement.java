class Solution {
    public int characterReplacement(String s, int k) {

        int n=s.length();
        int l=0;

        int maxLen=0;
        int maxfreq=0;
        int[] freq=new int[26];
        for(int r=0;r<n;r++){
            freq[s.charAt(r)-'A']++;


            maxfreq=Math.max(maxfreq,freq[s.charAt(r)-'A']);
            int len=r-l+1;

            while((r-l+1)-maxfreq>k){
                freq[s.charAt(l)-'A']--;
                
                l++;
                maxfreq=0;
                for(int i=0;i<26;i++){
                    maxfreq=Math.max(maxfreq,freq[i]);
                }

            }

            maxLen=Math.max(maxLen,r-l+1);
        }
        
        return maxLen;
    }
}