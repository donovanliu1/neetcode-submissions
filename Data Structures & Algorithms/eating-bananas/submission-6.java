class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxPileSize = 0;
        for (int pile : piles) maxPileSize = Math.max(pile, maxPileSize);
        int minRate = Integer.MAX_VALUE;
        int low = 1;
        int high = maxPileSize;
        while (low <= high){
            long hours = 0;
            int rate = (int) (((long) low + high) / 2);
            for (int pile : piles) hours += Math.ceilDiv(pile, rate);
            if (hours > h) low = rate+1;
            else if (hours == h){
                high = rate - 1;
                minRate = Math.min(minRate,rate);
            }
            else{
                high = rate - 1;
                minRate = Math.min(minRate,rate);
            }
        }   
        return minRate;
    }

}   
