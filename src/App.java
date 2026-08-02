import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;

public class App {

    public static Integer[] vetorDeNumeros() {
        return new Integer[] {
                87, 14, 63, 29, 95,
                // 41, 72, 8, 56, 33
        };
    }

    public static Pessoa[] vetorDePessoas() {
        return new Pessoa[] {
                new Pessoa("João", LocalDate.of(1990, 1, 1)),
                new Pessoa("Ana", LocalDate.of(1992, 2, 2)),
                new Pessoa("Maria", LocalDate.of(1995, 5, 5)),
                new Pessoa("Pedro", LocalDate.of(1993, 4, 4)),
                new Pessoa("Lucas", LocalDate.of(1991, 6, 6)),
                new Pessoa("Carlos", LocalDate.of(1988, 3, 3))
        };
    }

    public static void main(String[] args) {

        BubbleSort<Integer> bubbleSort = new BubbleSort<>();

        // Ordem crescente
        Integer[] numeros = vetorDeNumeros();
        System.out.println("Vetor não ordenado");
        System.out.println(Arrays.toString(numeros));

        bubbleSort.sortVerbose(numeros);
        System.out.println("=== Ordem crescente ===");
        System.out.println(Arrays.toString(numeros));

        // Ordem decrescente
        numeros = vetorDeNumeros();
        bubbleSort.sortVerbose(numeros, Comparator.reverseOrder());

        System.out.println("\n=== Ordem decrescente ===");
        System.out.println(Arrays.toString(numeros)+"\n");


        // Pessoas

        BubbleSort<Pessoa> bubbleSortPessoas = new BubbleSort<>();
        Pessoa[] pessoas = vetorDePessoas();
        bubbleSortPessoas.sort(pessoas);
        System.out.println(Arrays.toString(pessoas));
    }
}
