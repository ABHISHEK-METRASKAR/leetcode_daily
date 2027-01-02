class Solution {
    public int secondHighest(String s) {
        int max = Integer.MIN_VALUE;
        int secMax = Integer.MIN_VALUE;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

            if(!(ch <= 'z' && ch >='a') && s.charAt(i) - '0' > max){
                secMax = max;
                max = s.charAt(i) - '0';
            }else if(!(ch <= 'z' && ch >='a') &&s.charAt(i) - '0'> secMax && s.charAt(i) - '0'!= max){

                secMax = s.charAt(i) - '0';

            }
        }

        return secMax ==Integer.MIN_VALUE ?  -1 : secMax ;
    }
}