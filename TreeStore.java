import java.util.ArrayList;
import java.util.Scanner;

public class TreeStore {

    Scanner sc = new Scanner(System.in);
    int n = 7;
    int m = 6;

    ArrayList<Integer>[] arr;

    // Constructor
    TreeStore() {

        arr = new ArrayList[n + 1];

        // Initialize ArrayList for each node
        for (int i = 0; i <= n; i++) {
            arr[i] = new ArrayList<>();
        }

        // Input edges
        System.out.println("Enter " + m + " edges:");

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            arr[u].add(v);
            arr[v].add(u);   // Because tree is undirected
        }

        // Print adjacency list
        System.out.println("\nAdjacency List:");

        for (int i = 1; i <= n; i++) {
            System.out.print(i + " -> ");

            for (int z : arr[i]) {
                System.out.print(z + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        new TreeStore();
    }
}