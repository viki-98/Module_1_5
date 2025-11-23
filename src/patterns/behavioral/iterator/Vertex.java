package patterns.behavioral.iterator;


import java.util.LinkedList;
import java.util.List;

public class Vertex<T> {
    private final T data;

    private boolean visited;

    private List<Vertex<T>> neighbors = new LinkedList<>();

    public Vertex(T data) {
        this.data = data;
    }

    public boolean isVisited() {
        return visited;
    }

    public List<Vertex<T>> getNeighbors() {
        return neighbors;
    }

    public void setVisited(boolean visited) {
        this.visited = visited;
    }
}
