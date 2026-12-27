class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> list = new ArrayList<>();

        boolean[] arr = new boolean[101];

        for(int bulb : bulbs){
            if(!arr[bulb]){
                arr[bulb] = true;
                list.add(bulb);
            }
            else{
                int inx = list.indexOf(bulb);
                list.remove(inx);
                arr[bulb] = false;
            }
        }

        Collections.sort(list);

        return list;
    }
}