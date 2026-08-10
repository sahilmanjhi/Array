import java.util.*;
public class BackTracking {
    public static void Back(int i, int n, int arr[], ArrayList<Integer> temp) {
        // Base case
        if (i == n) {
            for (int x : temp) {
                System.out.print(x );
            }
            return;
        }

        // Take current element
        temp.add(arr[i]);
        Back(i + 1, n, arr, temp);

        // Backtrack (undo)
        temp.remove(temp.size() - 1);

        // Not take current element
        Back(i + 1, n, arr, temp);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        ArrayList<Integer> temp = new ArrayList<>();

        Back(0, n, arr, temp);
    }
}