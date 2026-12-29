import java.util.*;
public class Roboweight {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int X=sc.nextInt();
        int N=sc.nextInt();
        int[] arr=new int[N];
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }
        int Q=sc.nextInt();
        for(int i=0;i<Q;i++){
            int P=sc.nextInt();
            if(P<=arr.length){
                X=X+arr[P-1];
                arr[P-1]=-arr[P-1];
                System.out.println(X);
            }
        }

    }
}