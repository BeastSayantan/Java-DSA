class Solution {
    public int longestPalindrome(String[] words) {
        Map<String, Integer> mp = new HashMap<>();
        int result = 0;

        for(String word : words){
            String rev = new StringBuilder(word).reverse().toString();
            if(mp.getOrDefault(rev, 0) > 0){
                result += 4;
                mp.put(rev, mp.get(rev) - 1);
            } else
                mp.put(word, mp.getOrDefault(word, 0) + 1);
        }

        // for equal chars
        for(String word : mp.keySet()){
            if(word.charAt(0) == word.charAt(1) && mp.get(word) > 0){
                result += 2;
                break;
            }
        }
        return result;
    }
}