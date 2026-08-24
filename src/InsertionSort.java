import java.util.*;

public class InsertionSort<T extends Comparable<T>> {
    private long contaComparacoes;
    private long contaTrocas;

    public long getContaComparacoes() {
        return contaComparacoes;
    }

    public long getContaTrocas() {
        return contaTrocas;
    }

    public T[] sort(T[] inputArray) {
        for (int i = 1; i < inputArray.length; i++) {
            T currentValue = inputArray[i];

            int j = i - 1;
            while (j >= 0) {
                contaComparacoes++;
                if (inputArray[j].compareTo(currentValue) > 0) {
                    inputArray[j + 1] = inputArray[j];
                    contaTrocas++;
                    j--;
                } else {
                    break;
                }
            }
            inputArray[j + 1] = currentValue;
        }
        
        return inputArray;
    }
}