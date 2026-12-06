class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] freq=new int[128];
        int n=s.length();
        int max=0;
        int left=0;

        for(int r=0;r<n;r++){
            char ch=s.charAt(r);
            freq[ch]++;

            while(freq[ch]>1){
                freq[s.charAt(left)]--;
                left++;
            }

            max=Math.max(max, r-left+1);
        }

        return max;
    }
}