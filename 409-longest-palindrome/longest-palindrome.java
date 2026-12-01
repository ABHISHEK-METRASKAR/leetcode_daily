class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        if(s.length() == 1){
            return 1;
        }
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        int maxLen = 0;
        for(Character ch : map.keySet() ){
            if(map.get(ch) % 2 == 0){
                maxLen += map.get(ch);
            }
            else{
                maxLen += map.get(ch) - 1;
            }
        }

        return maxLen < s.length() ? maxLen + 1 : maxLen;
    }
}