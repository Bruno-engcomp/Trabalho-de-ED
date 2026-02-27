package Sort;




public class CombSort {
    // Achar proximo intervalo entre elementos
    int getNextIntervalo(int intervalo)
    {
        // Encolhe o intervalo pelo fator de encolhimento
        intervalo = (intervalo * 10) / 13;
        if (intervalo < 1)
            return 1;
        return intervalo;
    }

    // Funcao para sort arr[] usando Comb Sort
    void sort(int arr[])
    {
        int n = arr.length;

        // Inicializando intervalo
        int intervalo = n;

        // Inicializa troca como verdadeira
        // loop roda
        boolean trocado = true;

        // Continua rodando enquanto intervalo e maior que 1 e o ultimo
        // interacao causada pela
        while (intervalo != 1 || trocado == true) {
            // Achando proximo intervalo
            intervalo = getNextIntervalo(intervalo);

            // inicializa troca como falsa entao podemos
            // checar se a troca aconteceu ou nao
            trocado = false;

            // Compara todos os elementos com o intervalo atual
            for (int i = 0; i < n - intervalo; i++) {
                if (arr[i] > arr[i + intervalo]) {
                    // Troca arr[i] e arr[i+intervalo]
                    int temp = arr[i];
                    arr[i] = arr[i + intervalo];
                    arr[i + intervalo] = temp;

                    // Set trocado
                    trocado = true;
                }
            }
        }
    }

    // Driver metodo
    public static void main(String args[])
    {
        CombSort ob = new CombSort();
        int arr[] = { 8, 4, 1, 56, 3, -44, 23, -6, 28, 0 };
        ob.sort(arr);

        System.out.println("sorted array");
        for (int i = 0; i < arr.length; ++i)
            System.out.print(arr[i] + " ");
    }

}
