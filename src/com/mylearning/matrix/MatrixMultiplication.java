package com.mylearning.matrix;

public class MatrixMultiplication {
    public static void main(String[] args) throws Exception {
        int[][] a = {{2,3,4}, {6,7,4}};
        int[][] b = {{8,4}, {2, 9}};
        multiply(a, b);
    }
    static void multiply(int[][] a, int[][] b) throws Exception {
        int row1 = a.length;
        int column1 = a[0].length;
        int row2 = b.length;
        int column2 = b[0].length;
        int[][] c = new int[row1][column2];
        if(column1 != row2){
            throw new Exception("Matrix multiplication is not possible");
        } else {
            for(int i = 0; i<row1;i++){
                for(int j =0; j<column2;j++){
                    int sum = 0;
                    for (int k = 0; k<column2; k++){
                        sum += a[i][k]*b[k][j];
                    }
                    c[i][j] = sum;
                }
            }
        }
        // Resultant addition matrix
        System.out.println("Multiplication Matrix is: ");
        for(int i = 0; i < c.length; i++){
            for(int j = 0; j < c[0].length; j++){
                System.out.print(c[i][j] +" ");
            }
            System.out.println();
        }
    }
}
