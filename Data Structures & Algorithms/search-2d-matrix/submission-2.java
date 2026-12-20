class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int low = 0;
        int high = m * n - 1;
        while (low <= high){
            int medIndex = (low+high)/2;
            int row = medIndex/n;
            int col = medIndex%n;
            if (matrix[row][col] == target) return true;
            else if (matrix[row][col] > target) high = medIndex - 1;
            else low = medIndex + 1;
        }
        return false;
    }
}
