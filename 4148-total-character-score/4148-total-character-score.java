class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int score=0;
        int[] freq=new int[26];
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            freq[ch-'a']++;
        }

        for(int i=0;i<chars.length();i++){
            char ch=chars.charAt(i);
            score+=Math.min(limits[i], freq[ch-'a']);
        }

        return score;
    }
}