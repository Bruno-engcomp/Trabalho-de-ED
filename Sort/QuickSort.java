package Sort;

public class QuickSort {

    static int partition(int[] arr, int menor, int maior)
    {
        int pivo = arr[maior];

        int i = menor - 1;

        for (int j = menor; j <= maior - 1; j++) {
            if (arr[j] < pivo) {
                i++;
                troca(arr, i, j);
            }
        }

        troca(arr, i + 1, maior);
        return i + 1;
    }

    static void quickSort(int[] arr, int menor, int maior) {
        if (menor < maior) {

            // pi e a particao e retorna o indice do pivo
            int pi = partition(arr, menor, maior);

            // chamadas recursivas para elementos menores
            // e maiores ou elementos iguais
            quickSort(arr, menor, pi - 1);
            quickSort(arr, pi + 1, maior);
        }
    }
    static void troca(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {10, 7, 8, 9, 1, 5};
        int n = arr.length;

        quickSort(arr, 0, n - 1);

        for (int val : arr) {
            System.out.print(val + " ");
        }
    }
}
