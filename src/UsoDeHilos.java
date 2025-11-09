public class UsoDeHilos {
    public static void main (String[] args){
        int numHilos = 4;
        MiHilo[] hilos = new MiHilo[numHilos];
        long inicio = System.currentTimeMillis();
        hilos[0] = new MiHilo(1,100000);
        hilos[1] = new MiHilo(100001, 200000);
        hilos[2] = new MiHilo(200001, 300000);
        hilos[3] = new MiHilo(300001, 400000);
        for (int i = 0; i < numHilos; i++) {
            hilos[i].start();
        }
        for (int i = 0; i < numHilos; i++) {
            try {
                hilos[i].join();
                System.out.println("Ha funciona todo correctamente");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        long fin = System.currentTimeMillis();
        System.out.println("El programa ha tardado "+(fin - inicio)/1000+" segundos");
    }
}
class MiHilo extends Thread{
    int inicio;
    int fin;

    public MiHilo(int inicio, int fin) {
        this.fin = fin;
        this.inicio = inicio;
    }

    @Override
    public void run() {
        for (int i = inicio; i <= fin; i++) {
            if (ManeraSecuencial.esPrimo(i)){
                System.out.println("El numero "+i+" ES primo");
            } else{
                System.out.println("El numero "+i+" NO es primo");
            }
        }
    }

}