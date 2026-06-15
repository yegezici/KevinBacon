import java.util.*;
import java.io.*;

public class KevinBacon {

    class Vertex {
        String name;
        ArrayList<Vertex> neighbors;
        int distance;
        Vertex previous;

        Vertex(String name) {
            this.name = name;
            this.neighbors = new ArrayList<>();
            this.distance = -1;
            this.previous = null;
        }

        void addNeighbor(Vertex v) {
            if (!neighbors.contains(v)) {
                neighbors.add(v);
            }
        }
    }

    class Graph {
        ArrayList<Vertex> vertices;

        Graph() {
            vertices = new ArrayList<>();
        }

        Vertex findVertex(String name) {
            for (int i = 0; i < vertices.size(); i++) {
                if (vertices.get(i).name.equals(name)) {
                    return vertices.get(i);
                }
            }
            return null;
        }

        Vertex addVertex(String name) {
            Vertex v = findVertex(name);
            if (v == null) {
                v = new Vertex(name);
                vertices.add(v);
            }
            return v;
        }

        void addEdge(String name1, String name2) {
            Vertex v1 = addVertex(name1);
            Vertex v2 = addVertex(name2);
            v1.addNeighbor(v2);
            v2.addNeighbor(v1);
        }

        boolean hasVertex(String name) {
            return findVertex(name) != null;
        }
    }

    Graph graph;
    Vertex sourceActor;

    public KevinBacon() {
        graph = new Graph();
    }

    void loadGraph(String filename) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File(filename));
        
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.isEmpty()) continue;

            String[] parts = line.split("/");
            String movie = parts[0].trim();

            for (int i = 1; i < parts.length; i++) {
                graph.addEdge(movie, parts[i].trim());
            }
        }
        scanner.close();
    }

    void runBFS(String sourceName) {
        sourceActor = graph.findVertex(sourceName);
        
        for (int i = 0; i < graph.vertices.size(); i++) {
            Vertex v = graph.vertices.get(i);
            v.distance = -1;
            v.previous = null;
        }

        LinkedList<Vertex> queue = new LinkedList<>();
        
        sourceActor.distance = 0;
        queue.add(sourceActor);

        while (!queue.isEmpty()) {
            Vertex current = queue.removeFirst();

            for (int i = 0; i < current.neighbors.size(); i++) {
                Vertex neighbor = current.neighbors.get(i);
                
                if (neighbor.distance == -1) {
                    neighbor.distance = current.distance + 1;
                    neighbor.previous = current;
                    queue.add(neighbor);
                }
            }
        }
    }

    void printHistogram() {
        System.out.println("\nBacon number\tFrequency");
        System.out.println("--------------------------------------------------");
        
        int[] counts = new int[100];
        int infinity = 0;
        int maxBacon = 0;

        for (int i = 0; i < graph.vertices.size(); i++) {
            Vertex v = graph.vertices.get(i);
            
            if (isMovie(v.name)) continue;

            if (v.distance == -1) {
                infinity++;
            } else {
                int baconNum = v.distance / 2;
                counts[baconNum]++;
                if (baconNum > maxBacon) {
                    maxBacon = baconNum;
                }
            }
        }

        for (int i = 0; i <= maxBacon; i++) {
            if (counts[i] > 0) {
                System.out.println(i + "\t\t" + counts[i]);
            }
        }
        System.out.println("infinity\t" + infinity);
    }

    void processQueries(String filename) throws FileNotFoundException {
        System.out.println();
        Scanner scanner = new Scanner(new File(filename));

        while (scanner.hasNextLine()) {
            String actor = scanner.nextLine().trim();
            if (actor.isEmpty()) continue;

            Vertex v = graph.findVertex(actor);

            if (v == null || v.distance == -1) {
                System.out.println(actor + " has a Bacon number of infinity");
            } else {
                int baconNum = v.distance / 2;
                System.out.println(actor + " has a Bacon number of " + baconNum);

                Vertex current = v;
                while (current != sourceActor) {
                    Vertex movie = current.previous;
                    Vertex prevActor = movie.previous;
                    System.out.println(current.name + " was in \"" + movie.name + "\" with " + prevActor.name);
                    current = prevActor;
                }
            }
            System.out.println();
        }
        scanner.close();
    }

    boolean isMovie(String s) {
        return s.contains("(") && s.contains(")");
    }

    public static void main(String[] args) throws FileNotFoundException {
        KevinBacon app = new KevinBacon();
        app.loadGraph("movies.txt");

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the source actor: ");
        String start = input.nextLine();

        if (!app.graph.hasVertex(start)) {
            System.out.println("Actor is not found.");
            return;
        }

        app.runBFS(start);
        app.printHistogram();
        app.processQueries("test-sample.txt");
    }
}
