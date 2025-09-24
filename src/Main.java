import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int coluna_a = random.nextInt(2, 5);
        int linha_a = random.nextInt(2, 5);
        int linha_b = coluna_a;
        int coluna_b = random.nextInt(2,5);

        int[][] a = new int[linha_a][coluna_a];
        int [][] b = new int[linha_b][coluna_b];
        int [][] c = new int[linha_a][coluna_b];
        int aux;

        //Geração e impressão da Matriz A
        System.out.println("Matria A: ");
        for (int i=0 ; i < linha_a; i++){
            for (int j=0; j<coluna_a; j ++){
                a[i][j] = random.nextInt(4);
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }

        //Geração da matriz B
        System.out.println("Matria B: ");
        for (int i=0 ; i < linha_b; i++){
            for (int j=0; j<coluna_b; j ++){
                b[i][j] = random.nextInt(4);
                System.out.print(b[i][j] + "\t");
            }
            System.out.println();
        }

        //Multiplicação entre as matrizes

        for (int i = 0; i<linha_a;i++){
            for (int j = 0 ; j<coluna_b; j++){
                aux = 0;
                for (int k = 0; k< linha_b; k++){
                aux +=  a[i][j] + b[k][j];
                }
                c[i][j]=aux;
            }
        }

        //IMpressãp da matriz C
        System.out.println("Matriz C: ");
        for (int i=0 ; i < linha_a; i++){
            for (int j=0; j<coluna_b; j ++){
                c[i][j] = random.nextInt(4);
                System.out.print(c[i][j] + "\t");
            }
            System.out.println();
        }
    }
}