class Solution {

    private int findMax(int[] piles) {
        int max = 0;
        for (int pile : piles) {
            max = Math.max(pile, max);
        }
        return max;
    }

    private long calculateHours(int[] piles, int speed) {
        long total = 0;
        for (int pile : piles) {
            total += ((long) pile + speed - 1) / speed;
        }
        return total;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int maxPilePerHour = findMax(piles);
        int minPilePerHour = 1;
        int min = maxPilePerHour;
        while(minPilePerHour<=maxPilePerHour) {
            int mid = minPilePerHour + (maxPilePerHour-minPilePerHour)/2;
            long totalHours = calculateHours(piles, mid);
            if(totalHours>h) {
                minPilePerHour = mid + 1;
                continue;
            } else {
                if(mid<=min) {
                    min = mid;
                    maxPilePerHour = mid-1;
                } else {
                    minPilePerHour = mid+1;
                }
            }
        }
        return min;
        
    }
    
}
