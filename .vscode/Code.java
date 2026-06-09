import java.util.*;
public class Code {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        for(int i=0;i<n;i++){
            int[]arr =new int[2];
            for(int k=0;k<2;k++){
                arr[k]=sc.nextInt();
                if (arr[1]%2!=0){
                    System.out.println(arr[1]);
                }else{
                    System.out.println(0);
                }
            }
        }
    }
    
}
