class Solution {
    public int findCenter(int[][] edges) {

        // HashMap<Integer, Integer> map = new HashMap<>();

        // for(int i=0; i<edges.length; i++){
        //     map.put(edges[i][0], map.getOrDefault(edges[i][0], 0)+1);
        //     map.put(edges[i][1], map.getOrDefault(edges[i][1], 0)+1);
        // }
        // int center = 0;
        // for(int num : map.keySet()){
        //     if(map.get(num) > 1){
        //         center = num;
        //         break; 
        //     }
        // }

        // return center;

       HashMap<Integer, Integer> map  = new  HashMap<>();

       map.put(edges[0][0],1);
       map.put(edges[0][1],1);

       int center = 0;

       if(map.containsKey(edges[1][0])){
        center = edges[1][0];
       }
       else if(map.containsKey(edges[1][1])){
        center = edges[1][1];
       }

       return center;
    }
}