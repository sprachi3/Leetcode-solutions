class Solution {
    public long validSubstringCount(String word1, String word2) {
        if(word2.length()>word1.length()) return 0;

        Map<Character,Integer> map=new HashMap<>();
        for(char ch:word2.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        long result=0;
        int left=0;
        int missing=word2.length();

        for(int right=0;right<word1.length();right++){
            char c=word1.charAt(right);

            if(map.getOrDefault(c,0)>0) missing--;

            map.put(c,map.getOrDefault(c,0)-1);

            while(missing==0){
                result+=word1.length()-right;

                char remove=word1.charAt(left);
                map.put(remove,map.get(remove)+1);

                if(map.get(remove)>0){
                    missing++;
                }

                left++;
            }
        }
         return result;
        
    }
}