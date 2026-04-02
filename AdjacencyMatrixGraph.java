public class AdjacencyMatrixGraph {
    private int[][] matrix;
    private int vertices;
    private boolean isDirected;

    public AdjacencyMatrixGraph(int vertices, boolean isDirected) {
        this.vertices = vertices;
        this.isDirected = isDirected;
        this.matrix = new int[vertices][vertices];
    }

    public void addEdge(int source, int destination) {
        matrix[source][destination] = 1;
        if (!isDirected) matrix[destination][source] = 1;
    }

    public boolean hasEdge(int source, int destination) {
        return matrix[source][destination] != 0;
    }

    public void getNeighbors(int vertex) {
        System.out.print("Neighbors of vertex " + vertex + ": ");
        for (int i = 0; i < vertices; i++) {
            if (matrix[vertex][i] != 0) System.out.print(i + " ");
        }
        System.out.println();
    }

    public void removeEdge(int source, int destination) {
        matrix[source][destination] = 0;
        if (!isDirected) matrix[destination][source] = 0;
    }

    public void displayMatrix() {
        System.out.println("\nAdjacency Matrix:");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}