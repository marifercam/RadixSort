import java.io.*;
import java.util.*;

public class RadixSort {

    public static void main(String[] args) {

        List<Integer> lista = new ArrayList<>();

        // ------------------------------------
        // LECTURA DEL ARCHIVO (Persistencia)
        // ------------------------------------
        try (BufferedReader br = new BufferedReader(new FileReader("radix.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lista.add(Integer.parseInt(linea.trim()));
            }
        } catch (Exception e) {
            System.out.println("Error al leer radix.txt: " + e.getMessage());
            return;
        }

        int[] arr = lista.stream().mapToInt(i -> i).toArray();

        // ORDENAR
        radixSort(arr);

        // ------------------------------------
        // ESCRITURA DEL ARCHIVO (Persistencia)
        // ------------------------------------
        try (PrintWriter pw = new PrintWriter(new FileWriter("salida.txt"))) {
            for (int num : arr) {
                pw.println(num);
            }
        } catch (Exception e) {
            System.out.println("Error al escribir salida.txt: " + e.getMessage());
        }

        System.out.println("Radix Sort terminado. Revisa salida.txt");
    }

    // ------------------------------------
    // RADIX SORT
    // ------------------------------------
    public static void radixSort(int[] arr) {
        int max = obtenerMax(arr);

        // Se procesa cada dígito: 1, 10, 100, 1000...
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortPorDigito(arr, exp);
        }
    }

    /**
     * Obtiene el valor máximo del arreglo.
     */
    public static int obtenerMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    /**
     * Counting Sort por dígito (exp = 1, 10, 100, ...).
     */
    public static void countingSortPorDigito(int[] arr, int exp) {

        int n = arr.length;
        int[] salida = new int[n];
        int[] conteo = new int[10];

        // Contar ocurrencias del dígito actual
        for (int i = 0; i < n; i++) {
            int digito = (arr[i] / exp) % 10;
            conteo[digito]++;
        }

        // Convertir a conteo acumulado (posiciones)
        for (int i = 1; i < 10; i++) {
            conteo[i] += conteo[i - 1];
        }

        // Construir el arreglo ordenado para este dígito
        for (int i = n - 1; i >= 0; i--) {
            int digito = (arr[i] / exp) % 10;
            salida[conteo[digito] - 1] = arr[i];
            conteo[digito]--;
        }

        // Copiar a arr
        for (int i = 0; i < n; i++) {
            arr[i] = salida[i];
        }
    }
}
