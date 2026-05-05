import java.util.*;

public class problem2 {
    public static int minOperations(int[] A, int K) {
        int n = A.length;

                for (int i = 1; i < n; i++) {
            if ((A[i] - A[0]) % K != 0) {
                return -1;
            }
        }

        
        int[] B = new int[n];
        for (int i = 0; i < n; i++) {
            B[i] = A[i] / K;
        }

        
        Arrays.sort(B);
        int median = B[n / 2];

       
        int ops = 0;
        for (int i = 0; i < n; i++) {
            ops += Math.abs(B[i] - median);
        }

        return ops;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] A = new int[N];
        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
        }
        int K = sc.nextInt();

        System.out.println(minOperations(A, K));
    }
}
