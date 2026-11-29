class Solution {
    public long validSubstringCount(String word1, String word2) {
        if(word2.length()>word1.length()) return 0;

        int[] freq=new int[26];

        for(char ch:word2.toCharArray()){
            freq[ch-'a']++;
        }

        long result=0;
        int left=0;
        int missing=word2.length();

        for(int right=0;right<word1.length();right++){
            int index=word1.charAt(right)-'a';

            if(freq[index]>0){
                missing--;
            }

            freq[index]--;

            while(missing==0){
                result+=word1.length()-right;

                int leftI=word1.charAt(left)-'a';
                freq[leftI]++;

                if(freq[leftI]>0) missing++;

                left++;
            }
        }

        return result;
        
    }
}