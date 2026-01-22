package com.mylearning.matrix;

public class MatrixAddition {
    public static void main(String[] args){
        int[][] a = {{2,3}, {6,7}};
        int[][] b = {{8,4},{2, 9}};
        add(a, b);
    }
    static void add(int[][] a, int[][] b){
        int[][] c = new int[a.length][b.length];
        for(int i = 0; i<a.length;i++){
            for(int j =0; j<a[0].length;j++){
                c[i][j] = a[i][j]+b[i][j];
            }
        }
        // Resultant addition matrix
        System.out.println("Addition Matrix is: ");
        for(int i = 0; i < c.length; i++){
            for(int j = 0; j < c[0].length; j++){
                System.out.print(c[i][j] +" ");
            }
            System.out.println();
        }
    }
}
