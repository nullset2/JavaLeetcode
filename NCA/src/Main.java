/* * Find the NCA of two nodes in a tree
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
 * the NCA of 8 and 22 is 20
 * the NCA of 10 and 4 is 8
 * the NCA of 22 and 25 is 22
 *
 * SLN: from the root, find the route (using depth-first traversal) to the requested node and compute it as a list
 * e.g. route(10) => 20 8 12 10
 *      route(4) => 20 8 4
 *
 * Once you have two lists, the NCA is the last common value in both of them
 * This can be achieved by binsearching every value from the tail of the second list to its beginning against the first list
 */

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Main {
    static class Node{
        Node left;
        Node right;
        int val;

        public Node(int val){
            this.val = val;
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

//        System.out.println(nca(root, 10, 4));
//        System.out.println(nca(root, 8, 22));
//        System.out.println(nca(root, 22, 25));
        System.out.println(nca(root, 1, 0));
    }

    private static int nca(Node root, int node1, int node2) {
        List<Integer> route1 = route(root, node1);
        List<Integer> route2 = route(root, node2);
        int ans = -1;

        for(int i = route2.size()-1; i>=0; i--){
            if(find(route2.get(i), route1)) {
                ans = route2.get(i);
                break;
            }
        }

        return ans;
    }

    private static boolean find(int target, List<Integer> route) {
        for(int i = route.size()-1;i>=0;i--){
            if(route.get(i) == target)
                return true;
        }
        return false;
    }

    private static List<Integer> route(Node root, int target) {
        List<Integer> route = new ArrayList<>();
        Deque<Node> stack = new ArrayDeque<>();

        stack.push(root);

        while(!stack.isEmpty()){
            Node current = stack.pop();
            route.add(current.val);

            if(target == current.val)
                break;
            if(target > current.val && current.right != null)
                stack.push(current.right);
            else if(current.left != null)
                stack.push(current.left);
        }

        return route;
    }
}
