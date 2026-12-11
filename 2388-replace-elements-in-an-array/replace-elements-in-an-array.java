class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] op : operations) {

            int oldValue = op[0];
            int newValue = op[1];

            int idx = map.get(oldValue);

            nums[idx] = newValue;

            map.remove(oldValue);
            map.put(newValue, idx);
        }

        return nums;
    }
}