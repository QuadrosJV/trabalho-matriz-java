import java.util.Random;
import java.util.Scanner;



public class Matriz {
    private int[][] dados;
    private int linhas;
    private int colunas;


    public Matriz() {
    }

    public Matriz(int linhas, int colunas) {
        this.dados = new int[linhas][colunas];
        this.linhas = linhas;
        this.colunas = colunas;

    }

    public void preencherManual() {
        Scanner meuTeclado = new Scanner(System.in);
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                int valor = meuTeclado.nextInt();
                dados[i][j] = valor;

            }

        }
    }

            public void preencherAutomatico() {
                Random random = new Random();
                for (int i = 0; i < linhas; i++) {
                    for (int j = 0; j < colunas; j++) {
                        dados[i][j] = random.nextInt(100);
                    }

                }

            }


    public void mostrarMatriz() {
            for (int i = 0; i < linhas; i++) {
                for (int j = 0; j < colunas; j++) {
                    System.out.print(dados[i][j] + " ");
                }
                System.out.println();
            }
        }


    public void ordenarMatrizLinha() {
        for (int i = 0; i < linhas; i++) {
            for (int k = 0; k < colunas; k++) {
                for (int j = 0; j < colunas - 1; j++) {
                    if (dados[i][j] > dados[i][j + 1]) {
                        int temp = dados[i][j];
                        dados[i][j] = dados[i][j + 1];
                        dados[i][j + 1] = temp;
                    }
                }
            }
        }
    }


    public void ordenarMatrizColuna(){
        for (int j = 0; j < colunas; j++) {
            for (int k = 0; k < linhas; k++) {
                for (int i = 0; i < linhas - 1; i++) {
                    if (dados[i][j] > dados[i + 1][j]) {
                        int temp = dados[i][j];
                        dados[i][j] = dados[i + 1][j];
                        dados[i + 1][j] = temp;
                    }

                }
            }
        }
    }


        public void ordenarMatrizCompletaBubble() {
            int[] vetor = new int[linhas * colunas];
            int k = 0;

            for (int i = 0; i < linhas; i++) {
                for (int j = 0; j < colunas; j++) {
                    vetor[k] = dados[i][j];
                    k++;
                }
            }
                for (int passada = 0; passada < vetor.length; passada++) {
                    for (int j = 0; j < vetor.length - 1; j++) {
                        if (vetor[j] > vetor[j + 1]) {
                            int temp = vetor[j];
                            vetor[j] = vetor[j + 1];
                            vetor[j + 1] = temp;
                        }
                    }
                }
                        k = 0;
                        for (int l = 0; l < linhas; l++) {
                            for (int m = 0; m < colunas; m++) {
                                dados[l][m] = vetor[k];
                                k++;
                                
                            }
                        }
                    }

                    public void  ordenarMatrizCompletaMerge(){
                            int[] vetor = new int[linhas * colunas];
                            int k = 0;


                            for (int i = 0; i < linhas; i++) {
                                for (int j = 0; j < colunas; j++) {
                                    vetor[k] = dados[i][j];
                                    k++;
                                }
                            }

                            mergeSort(vetor, 0, vetor.length - 1);


                            k = 0;
                            for (int i = 0; i < linhas; i++) {
                                for (int j = 0; j < colunas; j++) {
                                    dados[i][j] = vetor[k];
                                    k++;
                                }
                            }
                        }


                    public void mergeSort(int[] vetor, int inicio, int fim){
                        if (inicio < fim){
                            int meio = (inicio + fim) / 2;
                            mergeSort(vetor, inicio, meio);
                            mergeSort(vetor, meio + 1, fim);
                            merge(vetor, inicio, meio, fim);
                        }
                    }

                    public void merge(int[] vetor, int inicio, int meio, int fim){
        int[] temp = new int[vetor.length];
        int i = inicio;
        int j = meio + 1;
        int k = inicio;

        while (i <= meio && j <= fim){
            if (vetor[i] <= vetor[j]){
                temp[k] = vetor[i];
                i++;
            }else{
                temp[k] = vetor[j];
                j++;
            }
            k++;
        }
        while (i <= meio){
            temp[k] = vetor[i];
            i++;
            k++;
        }
        while (j <= fim){
            temp[k] = vetor[j];
            j++;
            k++;
        }
        for (int x = inicio; x <= fim; x++){
            vetor[x] = temp[x];
        }
    }
}


