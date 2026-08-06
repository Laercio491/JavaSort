import java.util.*;

public class BubbleSortOpt<T extends Comparable<T>> {

    private void troca(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    
    public T[] sort(T[] array, Comparator<T> comparator) {
        int n = array.length;
        boolean troca;
        int fas=0;
        int tro=0;

        for (int fase = 1; fase < n; fase++) {
            troca = false;
            fas++;

            for (int j = 0; j < n - fase; j++) {
                if (comparator.compare(array[j], array[j + 1]) > 0) {
                    troca(array, j, j + 1);
                    troca = true;
                    tro++;
                }
            }

            // Se não houve troca, o vetor já está ordenado
            if (!troca) {
                break;
            }
        }

        System.out.println("Total de fases: "+fas+", Total de trocas:"+tro);
        return array;
    }

    public T[] sort(T[] array) {
        return sort(array, (a, b) -> a.compareTo(b));
    }
}