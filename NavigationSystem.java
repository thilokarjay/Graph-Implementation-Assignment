import java.util.*;

public class NavigationSystem {
    private Map<String, Integer> cityToIndex = new HashMap<>();
    private Map<Integer, String> indexToCity = new HashMap<>();
    private List<List<Edge>> adjacencyList;
    private int vertices;
    private boolean isDirected;

    public NavigationSystem(int vertices, boolean isDirected) {
        this.vertices = vertices;
        this.isDirected = isDirected;
        this.adjacencyList = new ArrayList<>(vertices);
        for (int i = 0; i < vertices; i++) adjacencyList.add(new ArrayList<>());
    }

    public void addCity(String name, int index) {
        cityToIndex.put(name, index);
        indexToCity.put(index, name);
    }

    public void addRoad(String source, String dest, int distance) {
        int u = cityToIndex.get(source);
        int v = cityToIndex.get(dest);
        adjacencyList.get(u).add(new Edge(v, distance));
        if (!isDirected) adjacencyList.get(v).add(new Edge(u, distance));
    }

    public void findShortestPath(String startCity, String endCity) {
        int start = cityToIndex.get(startCity);
        int end = cityToIndex.get(endCity);
        int[] dist = new int[vertices];
        int[] prev = new int[vertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[start] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{start, 0});

        while (!pq.isEmpty()) {
            int u = pq.poll()[0];
            if (u == end) break;
            for (Edge e : adjacencyList.get(u)) {
                if (dist[u] + e.weight < dist[e.destination]) {
                    dist[e.destination] = dist[u] + e.weight;
                    prev[e.destination] = u;
                    pq.add(new int[]{e.destination, dist[e.destination]});
                }
            }
        }
        printPath(startCity, endCity, dist[end], prev);
    }

    private void printPath(String s, String e, int d, int[] prev) {
        if (d == Integer.MAX_VALUE) return;
        List<String> path = new ArrayList<>();
        for (int at = cityToIndex.get(e); at != -1; at = prev[at]) path.add(indexToCity.get(at));
        Collections.reverse(path);
        System.out.println("Shortest path: " + String.join(" -> ", path) + " (" + d + "km)");
    }

    public void findAllPaths(String start, String end) {
        boolean[] visited = new boolean[vertices];
        List<String> path = new ArrayList<>();
        path.add(start);
        System.out.println("\nAll paths from " + start + " to " + end + ":");
        dfs(cityToIndex.get(start), cityToIndex.get(end), visited, path);
    }

    private void dfs(int curr, int end, boolean[] visited, List<String> path) {
        if (curr == end) {
            System.out.println(String.join(" -> ", path));
            return;
        }
        visited[curr] = true;
        for (Edge e : adjacencyList.get(curr)) {
            if (!visited[e.destination]) {
                path.add(indexToCity.get(e.destination));
                dfs(e.destination, end, visited, path);
                path.remove(path.size() - 1);
            }
        }
        visited[curr] = false;
    }

    public void display() {
        System.out.println("\n=== NAVIGATION MAP ===");
        for (int i = 0; i < vertices; i++) {
            System.out.print(indexToCity.get(i) + " [" + i + "]: ");
            for (Edge e : adjacencyList.get(i)) System.out.print("→ " + indexToCity.get(e.destination) + "(" + e.weight + "km) ");
            System.out.println();
        }
    }
}