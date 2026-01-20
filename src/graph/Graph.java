package graph;

import sun.misc.Queue;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Stack;

public class Graph {
    private int vertices;
    private LinkedList<Integer>[] adjacencyList;

    public Graph(int vertices){
        this.vertices = vertices;
        this.adjacencyList = new LinkedList[vertices];
        for (int i = 0; i < vertices; i++) {
            this.adjacencyList[i] = new LinkedList<>();
        }
    }
    public void addEdge(int source, int destination){
        this.adjacencyList[source].add(destination);
    }

    public void BFS(int start) throws InterruptedException {
        boolean[] visited = new boolean[this.vertices];
        Queue<Integer> queue = new Queue<>();

        visited[start] = true;
        queue.enqueue(start);

        while (!queue.isEmpty()){
            int node = queue.dequeue();
            System.out.println(node);
            for (int n:this.adjacencyList[node]){
                if (!visited[n]){
                    visited[n] = true;
                    queue.enqueue(n);
                }
            }
        }
    }

    public void DFS(int start) {
        boolean[] visited = new boolean[this.vertices];
        DFSUtil(start, visited);

    }

    private void DFSUtil(int start, boolean[] visited){
        System.out.println(start);
        visited[start] = true;

        for (int n:this.adjacencyList[start]){
            if (!visited[n]){
                DFSUtil(n, visited);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Graph graph = new Graph(5);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(0, 4);
        graph.addEdge(3, 2);
        graph.addEdge(2, 3);

        graph.BFS(0);
        System.out.println();
        System.out.println();
        graph.DFS(0);
    }

}
