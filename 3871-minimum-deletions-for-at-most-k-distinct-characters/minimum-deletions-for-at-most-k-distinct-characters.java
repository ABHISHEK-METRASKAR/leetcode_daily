class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        if (freq.size() <= k) {
            return 0;
        }

        List<Integer> counts = new ArrayList<>(freq.values());
        Collections.sort(counts);

        int deletions = 0;
        int toRemove = counts.size() - k;
        for (int i = 0; i < toRemove; i++) {
            deletions += counts.get(i);
        }

        return deletions;
    }

}