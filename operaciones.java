import java.util.Scanner;

public class operaciones {
    public static void main(String[] args) {
        completarMatrices();
    }

    public static void completarMatrices() {
        Scanner sc = new Scanner(System.in);
        int[][] matriz1 = new int[2][3];
        int[][] matriz2 = new int[2][3];
        int numeros1;
        int numeros2;
        // Ingreso de valores de la primer matriz
        System.out.println("Matriz n.1 ");
        for (int i = 0; i < 2; i++) {
            for (int o = 0; o < 3; o++) {
                System.out.print("[" + i + "][" + o + "] = ");
                numeros1 = sc.nextInt();
                matriz1[i][o] = numeros1;
            }
        }
        // Ingreso de valores de la segunda matriz
        System.out.println("Matriz n.2 ");
        for (int a = 0; a < 2; a++) {
            for (int b = 0; b < 3; b++) {
                System.out.print("[" + a + "][" + b + "] = ");
                numeros2 = sc.nextInt();
                matriz2[a][b] = numeros2;
            }
        }

        System.out.println("Matriz N.1");
        mostrarResultado(matriz1);
        System.out.println("Matriz N.2");
        mostrarResultado(matriz2);
        
        sumaMatrices(matriz1, matriz2);
        restaMatrices(matriz1, matriz2);
        multiplicacionMatrices(matriz1, matriz2);
        sc.close();
    }

    public static void sumaMatrices(int[][] valor1, int[][] valor2) {
        int[][] suma = new int[2][3];
        for (int a = 0; a < 2; a++) {
            for (int b = 0; b < 3; b++) {
                suma[a][b] = valor1[a][b] + valor2[a][b];
            }
        }
        System.out.println("Suma:");
        mostrarResultado(suma);
    }

    public static void restaMatrices(int[][] valores1, int[][] valores2) {
        int[][] resta = new int[2][3];
        for (int a = 0; a < 2; a++) {
            for (int b = 0; b < 3; b++) {
                resta[a][b] = valores1[a][b] - valores2[a][b];
            }
        }
        System.out.println("Resta:");
        mostrarResultado(resta);
    }

    public static void multiplicacionMatrices(int[][] numeros1, int[][] numeros2) {
        int[][] multiplicacion = new int[2][3];
        for (int a = 0; a < 2; a++) {
            for (int b = 0; b < 3; b++) {
                multiplicacion[a][b] = numeros1[a][b] * numeros2[a][b];
            }
        }
        System.out.println("Multiplicacion:");
        mostrarResultado(multiplicacion);
    }

    public static void mostrarResultado(int[][] matriz) {
        for (int i = 0; i < 2; i++) {
            System.out.print("|");
            for (int o = 0; o < 3; o++) {
                if (o < 2) {
                    System.out.print(matriz[i][o] + "\t");
                } else {
                    System.out.print(matriz[i][o]);
                }
            }
            System.out.println("|");
        }
    }
}

