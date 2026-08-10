import java.util.*;

public class Atcoder{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        String S = sc.next();
        String T = sc.next();

        boolean prefix = true;
        boolean suffix = true;
        for (int i = 0; i < n; i++) {
            if (S.charAt(i) != T.charAt(i)) {
                prefix = false;
                break;
            }
        }

        for (int i = 0; i < n; i++) {
            if (S.charAt(i) != T.charAt(m - n + i)) {
                suffix = false;
                break;
            }
        }

        if (prefix && suffix)
            System.out.println(0);
        else if (prefix)
            System.out.println(1);
        else if (suffix)
            System.out.println(2);
        else
            System.out.println(3);
    }
}