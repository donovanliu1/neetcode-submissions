class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        // if low < mid and mid < high: low is the min
        // if low < mid and mid > high: min is in right partition
        // if low > mid and mid < high: min is in left partition
        while (low < high){
            int mid = (low + high)/2;
            if (nums[mid] < nums[high]) high = mid;
            else low = mid+1;
        }
        return nums[(low+high)/2];
    }
}
