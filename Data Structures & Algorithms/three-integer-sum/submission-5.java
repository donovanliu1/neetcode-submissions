class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> triplets = new ArrayList<>();
        for (int a = 0; a < nums.length; a++){
            if (a > 0 && nums[a] == nums[a - 1]) continue;
            int i = a + 1;
            int j = nums.length-1;
            while (i < j){
                int num2 = nums[i];
                int num3 = nums[j];
                int sum = nums[a] + nums[i] + nums[j];
                if (sum == 0){
                    triplets.add(new ArrayList<>(Arrays.asList(nums[a], nums[i], nums[j])));
                    j--;
                    i++;
                    while (i < j && nums[i] == nums[i-1]) i++;
                    while (i < j && nums[j] == nums[j+1]) j--;
                }
                else if (sum > 0) j--;
                else if (sum < 0) i++;
            }
        }       
        return triplets;
    }
}
