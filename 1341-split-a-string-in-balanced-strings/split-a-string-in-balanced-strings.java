class Solution {
    public int balancedStringSplit(String s) {
       int count = 0;
       int rs = 0;
       int ls = 0;


       for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == 'R'){
                rs++;
            }
            else{
                ls++;
            }

            if(rs == ls){
                count++;
                rs = 0;
                ls = 0;
            }
       }

       return count;

    }
}