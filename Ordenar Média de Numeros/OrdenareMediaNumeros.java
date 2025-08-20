import java.util.Scanner;
import java.util.Arrays;

public class OrdenareMediaNumeros {
    public static void main (String [] args) {

        Scanner num = new Scanner(System.in);

        int[] numeros = new int[7];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print ("Digite o numero " + (i + 1) + ": ");
            numeros[i] = num.nextInt();
        }

        Arrays.sort(numeros);

        System.out.print ("Numeros em ordem crescente: ");
        for (int n : numeros) {
            System.out.print(n + " ");
        }
        System.out.println();

        int soma = 0; 
        for (int n : numeros) {
            soma += n;
        }
        double media = (double) soma / numeros.length;
        
        System.out.println("Media dos numeros: " + media);

    }
}