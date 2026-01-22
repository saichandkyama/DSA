package com.mylearning.algorithms;

public class BinarySearchTreeImpl {
    static Node root = null;
    public void add(int data) {
        Node n = new Node(data);//29
        if (root == null){// 40 == null fail
            root = n;
        }
        else {
            Node temp = root;
            if(n.data < root.data){// 29<40
                if(temp.left!=null) {
                     temp = temp.left;
                     if(n.data<temp.data) {
                         temp.left = n;
                     }
                     else {
                         temp.right = n;
                }
                }
            } else {
                if(temp.right!=null) {
                    temp = temp.right;
                    if(n.data<temp.data) {
                        temp.right = n;
                    }
                    else {
                        temp.left = n;
                    }
                }
            }
        }
    }

    public class Node {
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
        }
    }
}
