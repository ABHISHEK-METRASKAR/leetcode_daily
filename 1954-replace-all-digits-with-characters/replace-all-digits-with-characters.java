class Solution {
    public String replaceDigits(String s) {
      
        StringBuilder  result = new StringBuilder();
    
        for(int i=0; i<s.length(); i++){
            if(i % 2 != 0 ){
                int digit = s.charAt(i) - '0';
                char ch = s.charAt(i-1);

                result.append(shift(ch, digit));
            }
            else{
                result.append(s.charAt(i));
            }
        }

        return result.toString();
    }

    char shift(char ch, int digit){
        int num = ch + digit;

        char chh =  (char)num;
        
        return chh;
    }
}