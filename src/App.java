import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Cuantos maquillages desea agregar?");
        int n = scanner.nextInt();

        String [] lista = new String[n];

        //Pedir los nombres de los maquillajes
        for (int i = 0; i < n; i++){
            System.out.println("Ingrese el nombre del maquilaje: " + (i+1));
            lista[i] = scanner.next();
        }

        //Mostrar los nombres de los maquillajes
        System.out.println("Los maquillajes ingresados son:");
        for(int i = 0; i <n; i++){
            System.out.println((i+1) + ". " + lista[i]);
        }
    }
}
