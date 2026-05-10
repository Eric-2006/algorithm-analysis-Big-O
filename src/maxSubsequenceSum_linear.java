public class maxSubsequenceSum_linear {
    public maxSubsequenceSum_linear(int[] a) {
        int maxSum = 0;
        int thisSum = 0;
        int seqStart = 0;
        int seqEnd = 0;
        int startPosition = 0;
        int endPosition = 1;
        int numIter = 0;
        for (int i = startPosition; i < endPosition && i < a.length; i++) {
            numIter++;
            thisSum += a[i];
            if (i == endPosition - 1) {
                if (thisSum > maxSum) {
                    maxSum = thisSum;
                    seqStart = startPosition;
                    seqEnd = endPosition - 1;
                }
                thisSum = 0;
                i = startPosition - 1; //resto una posició a i, ja que, al no haver acabat el bucle, se suma +1 a i al repetir el for
                endPosition++;
                if (endPosition > a.length) {
                    startPosition++;
                    i = startPosition - 1; //resto una posició a i, ja que, al no haver acabat el bucle, se suma +1 a i al repetir el for
                    endPosition = startPosition + 1;
                }
            }
        }
        System.out.println("\nSolucion de orden lineal");
        System.out.println("Maximo: " + maxSum);
        System.out.println("Inicio: " + seqStart + " Final: " + seqEnd);
        System.out.println("numIter: " + numIter);
    }
}