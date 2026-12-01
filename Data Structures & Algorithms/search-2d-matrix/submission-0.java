class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;

        for (int i = 0; i < m; i++) {
            int n = matrix[i].length;

            int left = 0;
            int right = n - 1;

            while (left <= right) {
                int mid = (left + right) / 2;

                if (matrix[i][mid] == target) {
                    return true;
                } else if (matrix[i][mid] > target) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
        }

        return false;
    }
}
