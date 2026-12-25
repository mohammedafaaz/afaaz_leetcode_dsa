
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        int m = matrix.length, n = matrix[0].length;

        int s_row = 0, e_row = m - 1;
        int s_col = 0, e_col = n - 1;

        List<Integer> res = new ArrayList<>();

        while (s_row <= e_row && s_col <= e_col) {

            // 1. Left to Right
            for (int j = s_col; j <= e_col; j++) {
                res.add(matrix[s_row][j]);
            }
            s_row++;

            // 2. Top to Bottom
            for (int i = s_row; i <= e_row; i++) {
                res.add(matrix[i][e_col]);
            }
            e_col--;

            // 3. Right to Left
            if (s_row <= e_row) {
                for (int j = e_col; j >= s_col; j--) {
                    res.add(matrix[e_row][j]);
                }
                e_row--;
            }

            // 4. Bottom to Top
            if (s_col <= e_col) {
                for (int i = e_row; i >= s_row; i--) {
                    res.add(matrix[i][s_col]);
                }
                s_col++;
            }
        }

        return res;
    }
}
