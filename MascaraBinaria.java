
import java.util.Scanner;

public class MascaraBinaria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("Teclea la secuencia de números:");
        for (int i = 0; i < 10; i++) {
            System.out.print((i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        String mascara = getMask(numeros);
        System.out.println("La máscara que le corresponde es: " + mascara);
    }

    public static String getMask(int[] numeros) {
        StringBuilder resultado = new StringBuilder();
        for (int num : numeros) {
            if (num >= 0) {
                resultado.append("0");
            } else {
                resultado.append("1");
            }
        }
        return resultado.toString();
    }
}

