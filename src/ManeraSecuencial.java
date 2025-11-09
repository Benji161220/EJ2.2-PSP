public class ManeraSecuencial {
    public static void main(String[] args) {
        long inicio = System.currentTimeMillis();
        for (int i = 1; i <= 400000; i++) {
            if (esPrimo(i)){
                System.out.println("El numero "+i+" ES primo");
            } else{
                System.out.println("El numero "+i+" NO es primo");
            }
        }
        long fin = System.currentTimeMillis();
        System.out.println("El programa ha tardado "+(fin - inicio)/1000+" segundos");
    }
    public static boolean esPrimo(int numero){
        // Los números menores o iguales a 1 no son primos
        if (numero <= 1) {
            return false;
        }
        // Comprobamos si es divisible por algún número desde 2 hasta 'numero - 1'
        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                return false; // Si es divisible, no es primo
            }
        }
        return true; // Si no es divisible por ningún número, es primo
    }
}