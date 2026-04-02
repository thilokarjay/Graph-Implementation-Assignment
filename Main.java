public class Main {
    public static void main(String[] args) {
        System.out.println("--- Task 1: Matrix Graph ---");
        AdjacencyMatrixGraph matrixGraph = new AdjacencyMatrixGraph(4, false);
        matrixGraph.addEdge(0, 1);
        matrixGraph.addEdge(0, 2);
        matrixGraph.displayMatrix();
        matrixGraph.getNeighbors(0);

        System.out.println("\n--- Assignment 2: City Navigation ---");
        NavigationSystem nav = new NavigationSystem(5, false);
        nav.addCity("CityA", 0); nav.addCity("CityB", 1); 
        nav.addCity("CityC", 2); nav.addCity("CityD", 3); nav.addCity("CityE", 4);

        nav.addRoad("CityA", "CityB", 10);
        nav.addRoad("CityA", "CityC", 15);
        nav.addRoad("CityB", "CityD", 12);
        nav.addRoad("CityC", "CityD", 8);
        nav.addRoad("CityD", "CityE", 5);

        nav.display();
        nav.findShortestPath("CityA", "CityE");
        nav.findAllPaths("CityA", "CityD");
    }
}