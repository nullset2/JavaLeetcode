import java.util.*;

public class Main {
    public static int N = 9;

    public static void main(String[] args) {
        int[][] graph = new int[N][N];

        graph[0][1] = 1;
        graph[0][2] = 1;
        graph[0][3] = 1;
        graph[1][4] = 1;
        graph[1][5] = 1;
        graph[2][3] = 1;
        graph[2][6] = 1;
        graph[3][7] = 1;
        graph[3][8] = 1;

        System.out.println(dfs(graph, 0, 5));
    }

    private static int dfs(int[][] graph, int startNode, int goalNode) {
        Deque<Integer> stack = new ArrayDeque<>();
        boolean[] visited = new boolean[N];
        int current = startNode;

        stack.push(current);

        while(!stack.isEmpty()){
            if(!visited[current]){
                for (int j = N-1; j >= 0; j--) {
                    if (graph[current][j] != 0) {
                        stack.push(j);
                        if(j == goalNode){
                            return stack.size();
                        }
                    }
                }
                visited[current] = true;
            }
            current = stack.pop();
        }
        return 0;
    }

    private static List bfs(int[][] graph, int startNode) {
        Queue<Integer> queue = new ArrayDeque();
        List<Integer> output = new ArrayList<>();
        //visited array of N elements to avoid cycles
        boolean[] visited = new boolean[N];
        int current = startNode;
        queue.add(current);

        while(!queue.isEmpty()) {
            if(!visited[current]){
                for (int j = 0; j < N; j++) {
                    if (graph[current][j] != 0) {
                        queue.add(j);
                    }
                }
                output.add(current);
                visited[current] = true;
            }
            current = queue.remove();
        }

        //catch last element to get shifted from queue
        output.add(current);
        return output;
    }
}
