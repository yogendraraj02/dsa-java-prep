package Graphs;

import java.util.Scanner;

public class GraphDFS {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int v = scn.nextInt();
        int e = scn.nextInt();
        int[][] edges = new int[v][v];
        for(int i = 0; i < e ; i++){
            int fv = scn.nextInt();
            int sv = scn.nextInt();
            edges[fv][sv] = 1;
            edges[sv][fv] = 1;
        }
        print(edges);
    }

    private static void print(int [][]edges) {
        boolean[] visited = new boolean[edges.length];
        for(int i = 0; i < edges.length; i++){
            if(!visited[i]){
                printHelper(edges,i, visited);
            }
        }
    }

    private static void printHelper(int[][] edges, int sv, boolean[] visited) {
        System.out.println(sv);
        visited[sv] = true;
        int n = edges.length;
        for(int i = 0; i < n ; i++){
            if(edges[sv][i] == 1 && !visited[i]) {
                printHelper(edges, i, visited);
            }
        }
    }
}