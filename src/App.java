import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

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
                new Pessoa("Ana", LocalDate.of(1995, 2, 2)),
                new Pessoa("Maria", LocalDate.of(1995, 5, 5)),
                new Pessoa("Pedro", LocalDate.of(1993, 4, 4)),
                new Pessoa("Lucas", LocalDate.of(1991, 6, 6)),
                new Pessoa("Carlos", LocalDate.of(1988, 3, 3))
        };
    }

    private static Integer[] gerarVetorAleatorio(int n) {
        Random random = new Random();
        Integer[] vetor = new Integer[n];

        for (int i = 0; i < n; i++) {
            vetor[i] = random.nextInt(n * 10);
        }

        return vetor;
    }

    public static Integer[] carregarArquivo(String nomeArquivo) throws IOException {
        List<String> linhas = Files.readAllLines(Paths.get(nomeArquivo));
        Integer[] numeros = new Integer[linhas.size()];
        for (int i = 0; i < linhas.size(); i++) {
            numeros[i] = Integer.parseInt(linhas.get(i).trim());
        }
        return numeros;
    }

    public static void main(String[] args) {

        BubbleSort<Integer> bubbleSort = new BubbleSort<>();

        // // Ordem crescente
        // Integer[] numeros = vetorDeNumeros();
        // System.out.println("Vetor não ordenado");
        // System.out.println(Arrays.toString(numeros));

        // bubbleSort.sortVerbose(numeros);
        // System.out.println("=== Ordem crescente ===");
        // System.out.println(Arrays.toString(numeros));

        // // Ordem decrescente
        // numeros = vetorDeNumeros();
        // bubbleSort.sortVerbose(numeros, Comparator.reverseOrder());

        // System.out.println("\n=== Ordem decrescente ===");
        // System.out.println(Arrays.toString(numeros) + "\n");

        // // Pessoas

        // BubbleSort<Pessoa> bubbleSortPessoas = new BubbleSort<>();
        // Pessoa[] pessoas = vetorDePessoas();

        // Comparator<Pessoa> comparadorNomeData = (p1, p2) -> {
        //     int compNome = p1.getNome().compareTo(p2.getNome());

        //     if (compNome != 0) {
        //         return compNome;
        //     }

        //     return p1.getDataNascimento().compareTo(p2.getDataNascimento());
        // };

        // bubbleSortPessoas.sort(pessoas, comparadorNomeData);
        // for (Pessoa p : pessoas)
        //     System.out.println(p);

        // int n = 100000;
        // Integer[] numerosA = gerarVetorAleatorio(n);

        // BubbleSort<Integer> bubbleSortA = new BubbleSort<>();
        // // System.out.println("Original: " + Arrays.toString(numerosA));

        // // iniciar o contador de tempo
        // long inicio = System.currentTimeMillis();
        // bubbleSortA.sort(numerosA);

        // // finalizar contador
        // long fim = System.currentTimeMillis();
        // // mostrar;
        // System.out.println("Tempo = " + (fim - inicio) + " ms");

        // // System.out.println("Ordenado: " + Arrays.toString(numerosA));

        // BubbleSortOpt<Integer> bubbleSortopt = new BubbleSortOpt<>();
        // Integer[] num = vetorDeNumeros();
        // System.out.println("Vetor não ordenado");
        // System.out.println(Arrays.toString(num));

        // bubbleSortopt.sort(num);
        // System.out.println("=== Ordem crescente ===");
        // System.out.println(Arrays.toString(num));

        // // -----------------------------
        // Integer[] numalt;
        // try {
        //     numalt = carregarArquivo("numeros_aleatorios.txt");
        //     bubbleSort.sort(numalt);
        //     System.out.println(Arrays.toString(numalt));
        // } catch (IOException e) {
        //     System.out.println(e);
        //     e.printStackTrace();
        // }

        // selection sort
        int n=50;
        Integer[] numerosSeletion = gerarVetorAleatorio(n);
        Integer[] numerosBublleSort = numerosSeletion.clone();
        Integer[] numerosInsertionSort = numerosSeletion.clone();
        //System.out.println("Vetor gerado: " + Arrays.toString(numerosSeletion));
        long inicioS = System.currentTimeMillis();

        SelectionSort selectionSort = new SelectionSort<>();
        selectionSort.sort(numerosSeletion);
        // finalizar contador
        long fimS = System.currentTimeMillis();

        long inicioB = System.currentTimeMillis();
        bubbleSort.sort(numerosBublleSort);
        long fimB = System.currentTimeMillis();

        long inicioI = System.currentTimeMillis();
        InsertionSort insertionSort=new InsertionSort<>();
        insertionSort.sort(numerosInsertionSort);
        long fimI = System.currentTimeMillis();

        // mostrar;
        System.out.println("Tempo = " + (fimS - inicioS) + " ms");
        //System.out.println("Vetor gerado: " + Arrays.toString(numerosSeletion));
        System.out.println("Comparaçoes Selection: " + selectionSort.getContaComparacoes());
        System.out.println("Trocas Selection: " + selectionSort.getContaTrocas());
        System.out.println("-------");
        System.out.println("Tempo = " + (fimB - inicioB) + " ms");
        System.out.println("Comparaçoes Bubble: " + bubbleSort.getContaComparacoes());
        System.out.println("Trocas Bubble: " + bubbleSort.getContaTrocas());
        System.out.println("-------");
        System.out.println("Tempo = " + (fimI - inicioI) + " ms");
        System.out.println("Comparaçoes Insertion: " + insertionSort.getContaComparacoes());
        System.out.println("Trocas Insertion: " + insertionSort.getContaTrocas());
        //System.out.println("Vetor gerado: " + Arrays.toString(numerosSeletion))
    }

}
