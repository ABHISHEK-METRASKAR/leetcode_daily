class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        int left = 0;
        int right = 0;
        int moves = 0;

        Arrays.sort(seats);
        Arrays.sort(students);

        while(left < seats.length){
            moves += Math.abs(seats[left] - students[right]);
            left++;
            right++;
        }

        return moves;
    }
}