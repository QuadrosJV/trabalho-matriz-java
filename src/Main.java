
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner meuTeclado = new Scanner(System.in);

        System.out.print("Digite o número de linhas: ");
        int linhas = meuTeclado.nextInt();

        System.out.print("Digite o número de colunas: ");
        int colunas = meuTeclado.nextInt();

        Matriz matriz = new Matriz(linhas, colunas);

        int opcao;

        do {
            System.out.println("--------MENU--------");
            System.out.println("1 = Preencher manual");
            System.out.println("2 = Preencher automático");
            System.out.println("3 = Mostrar matriz");
            System.out.println("4 = Ordenar por linha");
            System.out.println("5 = Ordenar por coluna");
            System.out.println("6 = Ordenar completa (Bubble)");
            System.out.println("7 = Ordenar completa (Merge)");
            System.out.println("0 = Sair");
            System.out.print("Escolha: ");

            opcao = meuTeclado.nextInt();
            switch (opcao) {
                case 1:
                    System.out.println("Preenchimento manual:");
                    matriz.preencherManual();
                    break;

                case 2:
                    System.out.println("Preenchimento automático:");
                    matriz.preencherAutomatico();
                    break;

                case 3:
                    System.out.println("Matriz:");
                    matriz.mostrarMatriz();
                    break;

                case 4:
                    System.out.println("Ordenando por linha...");
                    matriz.ordenarMatrizLinha();
                    matriz.mostrarMatriz();
                    break;

                case 5:
                    System.out.println("Ordenando por coluna...");
                    matriz.ordenarMatrizColuna();
                    matriz.mostrarMatriz();
                    break;

                case 6:
                    System.out.println("Ordenando matriz completa (Bubble)...");
                    matriz.ordenarMatrizCompletaBubble();
                    matriz.mostrarMatriz();
                    break;

                case 7:
                    System.out.println("Ordenando matriz completa (Merge)...");
                    matriz.ordenarMatrizCompletaMerge();
                    matriz.mostrarMatriz();
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
