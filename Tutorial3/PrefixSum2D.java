public class PrefixSum2D {
    private int[][] prefix;

    public PrefixSum2D(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        prefix = new int[rows + 1][cols + 1];

        for (int r = 1; r <= rows; r++) {
            for (int c = 1; c <= cols; c++) {
                prefix[r][c] = matrix[r-1][c-1]
                              + prefix[r-1][c]
                              + prefix[r][c-1]
                              - prefix[r-1][c-1];
            }
        }
    }

    public int rangeSum(int r1, int c1, int r2, int c2) {
        return prefix[r2+1][c2+1]
             - prefix[r1][c2+1]
             - prefix[r2+1][c1]
             + prefix[r1][c1];
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        PrefixSum2D ps = new PrefixSum2D(matrix);
        System.out.println(ps.rangeSum(1, 1, 2, 2)); // Output: 28 (5+6+8+9)
    }
}
