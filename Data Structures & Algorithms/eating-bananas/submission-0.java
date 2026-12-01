class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;

        int left = 1;
        int right = 0;

        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        while (left < right) {
            int k = left + (right - left) / 2;

            int totalHours = 0;

            for (int pile : piles) {
                totalHours += (pile + k - 1) / k;
            }

            if (totalHours <= h) {
                right = k;
            } else {
                left = k + 1;
            }
        }

        return left;
    }
}
