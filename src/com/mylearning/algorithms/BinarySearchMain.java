package com.mylearning.algorithms;

public class BinarySearchMain {
    public static void main(String[] args) {
        BinarySearchTreeImpl binarySearchTree = new BinarySearchTreeImpl();
        binarySearchTree.add(40);
        binarySearchTree.add(30);
        binarySearchTree.add(29);
        binarySearchTree.add(39);
        binarySearchTree.add(50);
        binarySearchTree.add(49);
        binarySearchTree.add(70);
        System.out.println("Binary Search Tree: "+binarySearchTree);
    }
}
