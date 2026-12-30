/*
   Questions:

    Competencies: Ownership, Have Backbone Disagree and Commit, Problem Solving
    1. Tell me about a project where you had to work extra to be able to deliver it.
    2. Tell me about a situation at work where you had to defend your point even though everybody was against it.
 *
 * Print the periphery of a binary tree in counter-clockwise order
 * for example, given the following tree:
 *
 *                  20
 *                 /  \
 *                8   22
 *               / \    \
 *              4  12   25
 *                /  \
 *               10  14
 *
 * The counter-clockwise periphery is:
 * 20 8 4 10 14 25 22
 *
 * You may assume the Node definition to be the equivalent in your language of choice to the following Java:

    class Node { 
        int data; 
        Node left, right; 
      
        Node(int item) 
        { 
            data = item; 
            left = right = null; 
        } 
    } 
} */

public class Boundary {
    static class Node { 
        public int data; 
        public Node left, right; 
      
        public Node(int item) 
        { 
            data = item; 
            left = right = null; 
        } 
    } 

    public static void main(String[] args) {
        Node root = new Node(20); 
        root.left = new Node(8); 
        root.left.left = new Node(4); 
        root.left.right = new Node(12); 
        root.left.right.left = new Node(10); 
        root.left.right.right = new Node(14); 
        root.right = new Node(22); 
        root.right.right = new Node(25); 
        printPeriphery(root); 
    }

    public static void printLeftTopDown(Node node){
        if(node != null){
            if(node.left != null){
                System.out.println(node.data + " ");
                printLeftTopDown(node.left);
            } else if(node.right != null) {
                System.out.println(node.data + " ");
                printLeftTopDown(node.right);
            }
        }
    }

    public static void printLeaves(Node node){
        if(node != null){
            if(node.left == null && node.right == null){
                System.out.println(node.data + " ");
            }
            printLeaves(node.left);
            printLeaves(node.right);
        }
    }

    public static void printRightBottomUp(Node node){
        if(node != null){
            if(node.right != null) {
                printRightBottomUp(node.right);
                System.out.println(node.data + " ");
            } else if(node.left != null){
                printRightBottomUp(node.left);
                System.out.println(node.data + " ");
            }
        }
    }

    public static void printPeriphery(Node root){
        if(root != null){
            System.out.println(root.data);
            printLeftTopDown(root.left);
            printLeaves(root.left);
            printLeaves(root.right);
            printRightBottomUp(root.right);
        }
    }
}
