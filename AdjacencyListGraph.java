import java.util.*;

public class AdjacencyListGraph {
    private List<List<Integer>> adjacencyList;
    private int vertices;
    private boolean isDirected;

    public AdjacencyListGraph(int vertices, boolean isDirected) {
        this.vertices = vertices;
        this.isDirected = isDirected;
        this.adjacencyList = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; i++) adjacencyList.add(new ArrayList<>());
    }

    public void addEdge(int source, int destination) {
        adjacencyList.get(source).add(destination);
        if (!isDirected) adjacencyList.get(destination).add(source);
    }

    public void removeEdge(int source, int destination) {
        adjacencyList.get(source).remove(Integer.valueOf(destination));
        if (!isDirected) adjacencyList.get(destination).remove(Integer.valueOf(source));
    }

    public boolean hasEdge(int source, int destination) {
        return adjacencyList.get(source).contains(destination);
    }

    public void getNeighbors(int vertex) {
        System.out.println("Neighbors of " + vertex + ": " + adjacencyList.get(vertex));
    }
public int getDegree(int vertex) {
    return adjacencyList.get(vertex).size();
}
}