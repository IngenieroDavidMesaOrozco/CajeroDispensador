import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ATM cajero = new ATM();
        Scanner sc = new Scanner(System.in);

        System.out.println("Bienvenido al Cajero Automático");
        System.out.print("Ingrese la cantidad a retirar: ");
        int cantidad = sc.nextInt();

        cajero.retirar(cantidad);

        sc.close();
    }
}
