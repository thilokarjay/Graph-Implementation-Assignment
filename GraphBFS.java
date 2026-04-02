import java.util.*;

public class GraphBFS {
    public void implementBFS(AdjacencyListGraph graph, int startNode, int vertices) {
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[startNode] = true;
        queue.add(startNode);

        System.out.print("BFS Traversal: ");
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            System.out.print(curr + " ");
            // Logic to get neighbors and add to queue
        }
        System.out.println();
    }
}