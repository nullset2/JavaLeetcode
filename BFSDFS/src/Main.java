import java.util.*;

public class Main {

    public static void main(String[] args) {
        int[][] graph = new int[9][9];
        graph[0][1] = 1;
        graph[0][2] = 1;
        graph[0][3] = 1;
        graph[1][4] = 1;
        graph[1][5] = 1;
        graph[2][3] = 1;
        graph[2][6] = 1;
        graph[3][7] = 1;
        graph[3][8] = 1;

	    System.out.println(bfs(graph).toString());
        System.out.println(dfs(graph).toString());
    }

    private static List bfs(int[][] graph) {
        int n = graph.length;
        Deque<Integer> stack = new ArrayDeque<>();
        boolean[] visited = new boolean[graph.length];
        List<Integer> output = new ArrayList<>();

        int current = 0;
        stack.add(current);
        while(!stack.isEmpty()){
            current = (int) stack.remove();
            output.add(current);

            if(visited[current]){
                continue;
            } else {
                visited[current] = true;
            }

            for(int j = 0; j < n; j++){
                if(graph[current][j] != 0 && !visited[j]){
                    stack.add(j);
                }
            }
        }
        return output;
    }

    private static List dfs(int[][] graph) {
        int n = graph.length;
        Deque<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[graph.length];
        List<Integer> output = new ArrayList<>();

        int current = 0;
        queue.add(current);
        while(!queue.isEmpty()){
            current = (int) queue.pop();
            output.add(current);

            if(visited[current]){
                continue;
            } else {
                visited[current] = true;
            }

            for(int j = n-1; j >= 0; j--){
                if(graph[current][j] != 0 && !visited[j]){
                    queue.push(j);
                }
            }
        }
        return output;
    }
}
