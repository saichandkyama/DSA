package com.mylearning.matrix;

public class MatrixTranspose {
    public static void main(String[] args) throws Exception {
        int[][] a = {{2,3},{4,5}};
        transpose(a);
    }

    private static void transpose(int[][] a) throws Exception {
        int rows = a.length;
        int columns = a[0].length;
        int[][] transposeMatrix = new int[rows][columns];
        if(rows != columns){
            throw new Exception("Matrix transpose is not possible");
        } else {
            for(int m = 0; m<rows*columns; m++){
                    int i = m%rows;
                    int j = m/columns;
                    transposeMatrix[j][i] = a[i][j];
            }
        }
        // Resultant transpose matrix
        System.out.println("Transpose Matrix is: ");
        for(int i = 0; i < transposeMatrix.length; i++){
            for(int j = 0; j < transposeMatrix[0].length; j++){
                System.out.print(transposeMatrix[i][j] +" ");
            }
            System.out.println();
        }
    }
}
