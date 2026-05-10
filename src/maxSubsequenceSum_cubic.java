public class maxSubsequenceSum_cubic {
    public maxSubsequenceSum_cubic(int[] a) {
        int maxSum = 0;
        int thisSum;
        int seqStart = 0;
        int seqEnd = 0;
        int numIter = 0;
        for (int i = 0; i < a.length; i++) {
            numIter++;
            for (int j = i; j < a.length; j++) {
                numIter++;
                thisSum = 0;
                for (int k = i; k <= j; k++) {
                    numIter++;
                    thisSum += a[k];
                }
                if (thisSum > maxSum) {
                    maxSum = thisSum;
                    seqStart = i;
                    seqEnd = j;
                }
            }
        }
        System.out.println("Solucion de orden cubico");
        System.out.println("Maximo: " + maxSum);
        System.out.println("Inicio: " + seqStart + " Final: " + seqEnd);
        System.out.println("numIter: " + numIter);
    }
}