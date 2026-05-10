public class maxSubsequenceSum_quadratic {
    public maxSubsequenceSum_quadratic(int[] a){
        int maxSum = 0;
        int thisSum = 0;
        int seqStart = 0;
        int seqEnd = 0;
        int i, j;
        int startPosition = 0;
        int numIter = 0;
        for (i = startPosition; i < a.length; i++) {
            numIter++;
            for (j = startPosition; j <= i; j++) {
                numIter++;
                thisSum += a[j];
            }
            if (thisSum > maxSum) {
                maxSum = thisSum;
                seqStart = startPosition;
                seqEnd = j - 1; //resto l'última posició que se suma, però  no es treballa
            }
            thisSum = 0;
            if (i == a.length - 1) {
                startPosition++;
                i = startPosition - 1; //resto una posició a i, ja que, al no haver acabat el bucle, se suma +1 a i al repetir el for
            }
        }
        System.out.println("\nSolucion de orden cuadrado");
        System.out.println("Maximo: " + maxSum);
        System.out.println("Inicio: " + seqStart + " Final: " + seqEnd);
        System.out.println("numIter: " + numIter);
    }
}
