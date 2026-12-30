import java.util.*;

public class Main {
    public static int N = 6;

   public static void main(String[] args) {
       int[][] edges = new int[][] {new int[]{0,1},
                                    new int[]{0,2},
                                    new int[]{2,3},
                                    new int[]{2,4},
                                    new int[]{2,5}};

       int[][] graph = new int[N][N];

       for(int[] edge: edges){
           graph[edge[0]][edge[1]] = 1;
       }

       System.out.println(Arrays.toString(distancesInTree(N, graph)));
    }

    public static int[] distancesInTree(int n, int[][] graph) {
        int[] distances = new int[N];
        for (int startNode = 0; startNode < N; startNode++) {
            int currentDistance = 0;
            for (int goalNode = 0; goalNode < N; goalNode++) {
                if (startNode != goalNode) {
                    currentDistance += dfs(graph, startNode, goalNode);
                }
            }
            distances[startNode] = currentDistance;
        }
        return distances;
    }

    public static int dfs(int[][]graph, int startNode, int goalNode){
       Deque<Integer> stack = new ArrayDeque<>();
       boolean[] visited = new boolean[N];
       int distance = 0;

       stack.push(startNode);

        while (!stack.isEmpty()) {
           int current = stack.pop();
           if(!visited[current]){
               visited[current] = true;
               for (int j = N-1; j >= 0; j--) {
                   if (graph[current][j] != 0) {
                       stack.push(j);
                   }
               }
           }
       }

       return distance;
    }

}
