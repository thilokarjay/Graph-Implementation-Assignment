public class Main {
    public static void main(String[] args) {
        // Task 1: Matrix Graph [cite: 93-94]
        AdjacencyMatrixGraph matrix = new AdjacencyMatrixGraph(3, false);
        matrix.addEdge(0, 1);
        System.out.println("Matrix has edge 0-1? " + matrix.hasEdge(0, 1));
        matrix.getNeighbors(0);
        matrix.removeEdge(0, 1);
        System.out.println("After remove, has edge 0-1? " + matrix.hasEdge(0, 1));

        // Task 2: Weighted List [cite: 101-102]
        AdjacencyListWeightedGraph weighted = new AdjacencyListWeightedGraph(3, false);
        weighted.addWeightedEdge(0, 1, 50);
        System.out.println("\nWeighted has edge 0-1? " + weighted.hasEdge(0, 1));
        System.out.println("Degree of node 0: " + weighted.getDegree(0));

        // Task 3: Standard List [cite: 173-174]
        AdjacencyListGraph list = new AdjacencyListGraph(3, false);
        list.addEdge(0, 2);
        System.out.println("\nList has edge 0-2? " + list.hasEdge(0, 2));
        System.out.println("Degree of node 0: " + list.getDegree(0));

        // Assignment 2: Navigation System [cite: 204-215]
        NavigationSystem nav = new NavigationSystem(5, false);
        nav.addCity("A", 0); nav.addCity("B", 1); nav.addCity("C", 2); nav.addCity("D", 3); nav.addCity("E", 4);
        nav.addRoad("A", "B", 10); nav.addRoad("B", "D", 12); nav.addRoad("D", "E", 5);
        System.out.println("\n--- Navigation Results ---");
        nav.findShortestPath("A", "E");
    }
}