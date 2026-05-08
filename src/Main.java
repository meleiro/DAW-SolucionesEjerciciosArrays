import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int[] numeros = crearArrayEnteros();
        mostrarArrayConFor(numeros);
        mostrarArrayConForEach(numeros);

        int sumaFor = sumarConFor(numeros);
        int sumaForEach = sumarConForEach(numeros);

        System.out.println("Suma con for: " + sumaFor);
        System.out.println("Suma con for-each: " + sumaForEach);

        System.out.println("Mayor número: " + encontrarMayor(numeros));

        double[] notas = {4.5, 6.0, 7.8, 3.2, 9.0};

        System.out.println("Número de aprobados: " + contarAprobados(notas));
        System.out.println("Media de notas: " + calcularMedia(notas));

        String[] nombres = {"Ana", "Luis", "Marta", "Pedro"};

        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un nombre a buscar: ");
        String nombreBuscado = sc.nextLine();

        if (buscarNombre(nombres, nombreBuscado)) {
            System.out.println("Encontrado");
        } else {
            System.out.println("No encontrado");
        }

        int[] invertido = invertirArray(numeros);
        System.out.println("Array invertido:");
        mostrarArrayConFor(invertido);

        int[][] matriz = crearMatriz3x3();
        mostrarMatriz(matriz);

        double[][] notasAlumnos = {
                {8.5, 7.0, 6.5},
                {6.0, 10.0, 6.7},
                {9.5, 8.9, 5.7}
        };

        calcularMediaPorFilas(notasAlumnos);

        sc.close();
    }

    // Ejercicio 1
    public static int[] crearArrayEnteros() {
        int[] numeros = new int[5];

        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;

        return numeros;
    }

    // Ejercicio 1
    public static void mostrarArrayConFor(int[] numeros) {
        System.out.println("Array mostrado con for:");

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
    }

    // Ejercicio 2
    public static void mostrarArrayConForEach(int[] numeros) {
        System.out.println("Array mostrado con for-each:");

        for (int numero : numeros) {
            System.out.println(numero);
        }
    }

    // Ejercicio 3
    public static int sumarConFor(int[] numeros) {
        int suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }

        return suma;
    }

    // Ejercicio 3
    public static int sumarConForEach(int[] numeros) {
        int suma = 0;

        for (int numero : numeros) {
            suma += numero;
        }

        return suma;
    }

    // Ejercicio 4
    public static int encontrarMayor(int[] numeros) {
        int mayor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        return mayor;
    }

    // Ejercicio 5
    public static int contarAprobados(double[] notas) {
        int contador = 0;

        for (double nota : notas) {
            if (nota >= 5) {
                contador++;
            }
        }

        return contador;
    }

    // Ejercicio 6
    public static boolean buscarNombre(String[] nombres, String nombreBuscado) {
        for (String nombre : nombres) {
            if (nombre.equalsIgnoreCase(nombreBuscado)) {
                return true;
            }
        }

        return false;
    }

    // Ejercicio 7
    public static double calcularMedia(double[] notas) {
        double suma = 0;

        for (double nota : notas) {
            suma += nota;
        }

        return suma / notas.length;
    }

    // Ejercicio 8
    public static int[] invertirArray(int[] numeros) {
        int[] invertido = new int[numeros.length];

        for (int i = 0; i < numeros.length; i++) {
            invertido[i] = numeros[numeros.length - 1 - i];
        }

        return invertido;
    }

    // Ejercicio 9
    public static int[][] crearMatriz3x3() {
        int[][] matriz = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        return matriz;
    }

    // Ejercicio 9
    public static void mostrarMatriz(int[][] matriz) {
        System.out.println("Matriz 3x3:");

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Ejercicio 10
    public static void calcularMediaPorFilas(double[][] notasAlumnos) {
        System.out.println("Media por alumno:");

        for (int i = 0; i < notasAlumnos.length; i++) {
            double suma = 0;

            for (int j = 0; j < notasAlumnos[i].length; j++) {
                suma += notasAlumnos[i][j];
            }

            double media = suma / notasAlumnos[i].length;
            System.out.println("Alumno " + (i + 1) + " → media = " + media);
        }
    }
}