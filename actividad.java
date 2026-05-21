import java.util.Scanner;
import java.util.Arrays;

public class actividad {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int suma = 0;
        int[] temperatura =new int[8];
        for(int T = 0; T < temperatura.length; T++){
            System.out.println("ingrese la temperatura: " + T + ": ");
            temperatura[T] = sc.nextInt();

        }for(int t : temperatura){
            suma += t;
        }
        int promedio = suma / temperatura.length;
        System.out.println("El promedio es: " + promedio);

        int mayor = temperatura[0];
        for (int i = 1; i < temperatura.length; i++) {
            if (temperatura[i] > mayor){
                mayor = temperatura[i];
            }
            int menor = temperatura[0];
        for (int j = 1; j < temperatura.length; j++) {
            if (temperatura[j] < menor) {
                menor = temperatura[j];
            }
        }
            System.out.println("Temperatura mayor:  " + mayor);
            System.out.println("Temperatura menor:  " + menor);



            sc.close(); 
        }
    }
    }


