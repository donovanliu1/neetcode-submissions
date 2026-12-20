class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        while (low <= high){
            int medIndex = (low+high)/2;
            if (nums[medIndex] == target) return medIndex;
            if (nums[medIndex] < target) low = medIndex + 1;
            else high = medIndex - 1;
            
        }
        return -1;
    }
}
