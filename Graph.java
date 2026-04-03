import java.util.*;
import java.util.LinkedList;
public class Graph{
    public static void bfs(int start, ArrayList<ArrayList<Integer>>graph,boolean [] visited){
        // Queue<Integer> q =new LinkedList<>();
        Queue <Integer> q = new LinkedList<>();
        q.add(start);
        visited[start] =true;
        while(!q.isEmpty()){
            int curr = q.remove();
            System.out.println(curr+" ");
            for (int i:graph.get(curr)) {
                if(!visited[i]){
                    visited[i] = true;
                    q.add(i);
                }
            }
        }
    }
    public static void main(String[] args) {
    int v=5;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        
        }
        adj.get(0).add(1);
        adj.get(0).add(2);

        adj.get(1).add(0);
        adj.get(1).add(3);

        adj.get(2).add(0);
        adj.get(2).add(4);

        adj.get(3).add(1);
        adj.get(4).add( 2);

        boolean [] visited = new boolean[v];
        System.out.println("BFS Traversal");
        bfs(0,adj,visited);
    }



// public static void main(String[] args) {
//     int v=5;
//     System.out.println("BFS Traversal");
//     for (int i = 0; i < v; i++) {
//         System.out.println(i);
//     }
// }
}