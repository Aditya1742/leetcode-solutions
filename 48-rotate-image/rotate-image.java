class Solution {
    public void rotate(int[][] matrix) {
        //Frist transpose the matrix;
        int n = matrix.length;
        for(int i = 0; i < n-1; i++) {
            for(int j = i+1; j < n; j++) {
                swap(matrix, i, j);
            }
        }
        reverse(matrix);
    }
    void reverse(int[][] matrix) {
        for(int index = 0; index < matrix.length; index++) {
            int i = 0;
            int j = matrix.length-1;
            while(i<j) {
                int temp = matrix[index][i];
                matrix[index][i] = matrix[index][j];
                matrix[index][j] = temp;
                i++;
                j--;
            }
        }
    }
    void swap(int[][] matrix, int i, int j) {
        int temp = matrix[i][j];
        matrix[i][j] = matrix[j][i];
        matrix[j][i] = temp;
    }
}