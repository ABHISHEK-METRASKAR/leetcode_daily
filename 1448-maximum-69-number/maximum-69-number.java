class Solution {
    public int maximum69Number (int num) {
        // String s = String.valueOf(num);
        // StringBuilder result = new StringBuilder();
        // boolean first6 = false;

        // for(int i=0; i<s.length(); i++ ){
        //     if(s.charAt(i) == '9'){
        //         result.append(s.charAt(i));
        //     }else if(s.charAt(i) == '6' && first6 == false){
        //         first6 = true;
        //         result.append('9');
        //     }else{
        //         result.append(s.charAt(i));
        //     }
        // }

        // String r = result.toString();
        // int re = Integer.parseInt(r);

        // return re;

        return Integer.parseInt(String.valueOf(num).replaceFirst("6", "9"));

    }
}