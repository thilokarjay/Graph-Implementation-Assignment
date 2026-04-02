import java.util.*;

public class AdjacencyListWeightedGraph {
    private List<List<Edge>> adjacencyList;
    private int vertices;
    private boolean isDirected;

    public AdjacencyListWeightedGraph(int vertices, boolean isDirected) {
        this.vertices = vertices;
        this.isDirected = isDirected;
        this.adjacencyList = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; i++) adjacencyList.add(new ArrayList<>());
    }

    public void addWeightedEdge(int source, int destination, int weight) {
        adjacencyList.get(source).add(new Edge(destination, weight));
        if (!isDirected) adjacencyList.get(destination).add(new Edge(source, weight));
    }

    public boolean hasEdge(int source, int destination) {
        for (Edge e : adjacencyList.get(source)) {
            if (e.destination == destination) return true;
        }
        return false;
    }

    public void getNeighbors(int vertex) {
        System.out.print("Neighbors of " + vertex + ": ");
        for (Edge e : adjacencyList.get(vertex)) {
            System.out.print("-> " + e.destination + "(" + e.weight + "km) ");
        }
        System.out.println();
    }

    public int getDegree(int vertex) {
        return adjacencyList.get(vertex).size();
    }
}