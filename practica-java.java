import java.util.Random;

public class Main {

    public static void main(String[] args) {
        
        Random rand = new Random();
        
        int numeros[] = new int[500];
        int suma = 0;
        
        // cargo el array con numeros random entre 10 y 1000
        for(int i = 0; i < 500; i++){
            numeros[i] = rand.nextInt(991) + 10;
            suma = suma + numeros[i];
        }
        
        double promedio = (double) suma / 500;
        
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}