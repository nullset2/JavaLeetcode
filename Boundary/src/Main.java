import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    static class Node {
        public int val;
        public Node left, right;

        public Node(int item)
        {
            val = item;
            left = right = null;
        }
    }

    /* Boundary
       Given a tree (not necessarily BT), print out the counterclockwise "Edge" or "Boundary"

       For example,

                4
              /   \
             2     6
            / \   / \
           1   3 5   7


      Print
        4 2 1 3 5 7 6
     */
    public static void main(String[] args) {
        Node root = new Node(4);
        root.left = new Node(2);
        root.left.left = new Node(1);
        root.left.right = new Node(3);
        root.right = new Node(6);
        root.right.left = new Node(5);
        root.right.right = new Node(7);

        List<Integer> data = new ArrayList<>();

        printLeft(root, data);
        printLeaves(root, data);
        printRightBottomUp(root, data);
        System.out.println(data.toString());

        /*=====================================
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
         * 20 8 4 10 14 25 22 */

        root = new Node(20);
        root.left = new Node(8);
        root.left.left = new Node(4);
        root.left.right = new Node(12);
        root.left.right.left = new Node(10);
        root.left.right.right = new Node(14);
        root.right = new Node(22);
        root.right.right = new Node(25);

        data = new ArrayList<>();

        printLeft(root, data);
        printLeaves(root, data);
        printRightBottomUp(root, data);
        System.out.println(data.toString());
    }

    private static void printRightBottomUp(Node root, List data) {
        if (root == null) return;
        printRightBottomUp(root.right, data);

        if(!data.contains(root.val))
            data.add(root.val);
    }

    private static void printLeaves(Node root, List data) {
        if(root == null){
            return;
        }
        if (root.left == null && root.right == null){
            if(!data.contains(root.val))
                data.add(root.val);
            return;
        }
        printLeaves(root.left, data);
        printLeaves(root.right, data);
    }

    private static void printLeft(Node root, List data) {
        if (root == null) return;
        if(!data.contains(root.val))
            data.add(root.val);
        printLeft(root.left, data);
    }


}
