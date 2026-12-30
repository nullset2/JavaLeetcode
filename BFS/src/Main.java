import java.util.*;

public class Main {
    static class Node {
        public int val;
        public Node left, right;

        public Node(int val)
        {
            this.val = val;
            left = right = null;
        }
    }

    public static void main(String[] args) {
	/* Given a Tree, traverse it Breadth-first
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
     * 8 22 (dequeue 8)
     * 22 4 12 (dequeue 22)
     * 4 12 25
     *
     * the BF traversal is
     * 20
     * 8 22
     * 4 12 25
     * 10 14
	 */
        Node root = new Node(20);
        root.left = new Node(8);
        root.left.left = new Node(4);
        root.left.right = new Node(12);
        root.left.right.left = new Node(10);
        root.left.right.right = new Node(14);
        root.right = new Node(22);
        root.right.right = new Node(25);

        traverseBFS(root);
    }

    private static void traverseBFS(Node root) {
        if(root == null) return;

        Queue<Node> queue = new ArrayDeque<>();
        Node current = root;
        List<Integer> data = new ArrayList<>();
        queue.add(current);

        do {
            current = (Node) queue.remove();
            if(current.left != null) queue.add(current.left);
            if(current.right != null) queue.add(current.right);
            data.add(current.val);
        } while (!queue.isEmpty());

        System.out.println(data.toString());
    }


}
