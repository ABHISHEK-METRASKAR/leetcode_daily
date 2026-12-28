class Solution {
    public String maximumOddBinaryNumber(String s) {
        StringBuilder ones = new StringBuilder();
        StringBuilder zeros = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '1'){
                ones.append('1');
            }
            else{
                zeros.append('0');
            }
        }

        if(ones.length() == 1){
            return zeros.append('1').toString();
        }
        else{
            ones.deleteCharAt(0);
            ones.append(zeros.append('1'));
        }

        

        return ones.toString();
    }
}