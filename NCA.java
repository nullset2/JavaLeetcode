import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.Optional;
import java.util.List;
import java.util.ArrayList;

public class NCA{

	static class Node{
		private int data;
		public Node left;
		public Node right;

		public Node(){
		}

		public Node(int data){
			this.data = data;
			this.left = null;
			this.right = null;
		}
	}

	/*

				 5
			  /     \
            1        7
           / \      /  \
          0   3    6    9
             / \       / \
            2   4     8   10
	*/

	public static void main(String[] args){
		Node tree = new Node(5);
		tree.left = new Node(1);
		tree.right = new Node(7);

		tree.left.left = new Node(0);
		tree.left.right = new Node(3);
		tree.left.right.left = new Node(2);
		tree.left.right.right = new Node(4);

		tree.right.left = new Node(6);
		tree.right.right = new Node(9);
		tree.right.right.left = new Node(8);
		tree.right.right.right = new Node(10);

		Optional<Node> result = findNCA(tree, 10, 8);

		System.out.println(result.map(r->r.data).orElse(Integer.MIN_VALUE));
	}

	private static Optional<Node> findNCA(Node root, int value1, int value2){
		Optional<List<Node>> route1 = traverseDepthFirst(root, value1);
		Optional<List<Node>> route2 = traverseDepthFirst(root, value2);

		if(!route1.isPresent() || !route2.isPresent())
			return Optional.empty();

		for(Node current : route1.get()){
			if(binsearch(route2.get(), current))
				return Optional.of(current);
		}

		return Optional.empty();
	}

	private static boolean binsearch(List<Node> nodes, Node target){
		int n = nodes.size();
		int head = 0;
		int tail = n-1;
		Node pivot = null;

		while(tail >= head){
			int mid = (head+tail)/2;
			pivot = nodes.get(mid);

			if(target.data == pivot.data) 
				return true;
			else if(target.data < pivot.data)
				tail = mid-1;
			else
				head = mid+1;
		}

		return false;
	}

	private static List<Node> sort(List<Node> nodes){
		int n = nodes.size();
		if(n <= 1)
			return nodes;

		int mid = n/2;
		List<Node> left = new ArrayList<>();
		List<Node> right = new ArrayList<>();

		for(int i = 0; i < mid; i++){
			left.add(nodes.get(i));
		}

		for(int i = 0; i < n-mid; i++){
			right.add(nodes.get(mid+i));
		}

		return merge(sort(left), sort(right));
	}

	private static List<Node> merge(List<Node> left, List<Node> right){
		int i = 0;
		int j = 0;

		int n = left.size();
		int m = right.size();

		List<Node> merged = new ArrayList<>();

		for(int k = 0; k < (n+m); k++){
			if(j >= m)
				merged.add(left.get(i++));
			else if(i >= n)
				merged.add(right.get(j++));
			else if(left.get(i).data >= right.get(j).data)
				merged.add(left.get(i++));
			else 
				merged.add(right.get(j++));
		}

		return merged;
	}

	private static Optional<List<Node>> traverseDepthFirst(Node current, int target){
		return traverseDepthFirst(new ArrayList<Node>(), current, target);
	}

	private static Optional<List<Node>> traverseDepthFirst(List<Node> soFar, Node current, int target){
		if(current == null)
			return Optional.empty();

		soFar.add(current);

		if(current.data == target) 
			return Optional.of(soFar);
		else if(current.data < target)
			return traverseDepthFirst(soFar, current.right, target);
		return traverseDepthFirst(soFar, current.left, target);
	}

}