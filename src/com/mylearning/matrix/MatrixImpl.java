package com.mylearning.matrix;

import java.util.Scanner;

public class MatrixImpl {
    public static void main(String[] args){
        int[][] matrix = new int[2][2];
        Scanner sc = new Scanner(System.in);
        System.out.println("Length of the matrix: "+ matrix.length);
        // Adding the elements
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[0].length; j++){
                System.out.println("Please enter the value for "+ "("+ i+","+j+")");
                int data = sc.nextInt();
                matrix[i][j] = data;
            }
        }
        // Accessing the elements
        System.out.println("Matrix is: ");
            for(int i = 0; i < matrix.length; i++){
                for(int j = 0; j < matrix[0].length; j++){
                    System.out.print(matrix[i][j] +" ");
                }
                System.out.println();
            }
    }
}
