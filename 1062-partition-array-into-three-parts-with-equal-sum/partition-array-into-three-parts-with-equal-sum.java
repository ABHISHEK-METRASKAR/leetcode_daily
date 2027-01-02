class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        
        int right = arr.length-1;

        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];

        for(int i=1; i<arr.length; i++){
            prefix[i] = prefix[i-1] + arr[i];
        }

        for(int left=0; left<prefix.length-1; left++){
            for(int mid=left+1; mid<right; mid++ ){

                int first = prefix[left];
                int second = prefix[mid] - prefix[left];
                int third = prefix[right] - prefix[mid];
                if( first == second && second == third){
                    return true;
                }
            }  
        }
        return false;
    }
}