package ATT_01;

import java.util.Scanner;

public class ProblemaD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        
        int N = sc.nextInt();
        long[] A = new long[N];
        for (int i = 0; i < N; i++) A[i] = sc.nextLong();

        long maxSum = Long.MIN_VALUE;

        // Testa todos os passos k de 1 até N/2
        for (int k = 1; k <= N / 2; k++) {
            // Para cada k, existem k possíveis pontos de início
            for (int start = 0; start < k; start++) {
                long currentSum = 0;
                // Soma todos os elementos na sequência definida por k
                for (int j = start; j < N; j += k) {
                    currentSum += A[j];
                }
                if (currentSum > maxSum) maxSum = currentSum;
                
                // Nota: Se o problema permitir subsequências parciais dentro do passo k,
                // usaríamos o algoritmo de Kadane aqui. Pelos exemplos, a soma é da
                // sequência completa do início ao fim com passo k.
            }
        }

        System.out.println(maxSum);
        sc.close();
    }
}