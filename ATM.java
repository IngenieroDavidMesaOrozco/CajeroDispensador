
// Clase cliente que arma la cadena de responsabilidad
public class ATM {
    private Dispensador cadena;

    public ATM() {
        // Crear dispensadores
        Dispensador100 d100 = new Dispensador100();
        Dispensador50 d50 = new Dispensador50();
        Dispensador20 d20 = new Dispensador20();
        Dispensador10 d10 = new Dispensador10();
        Dispensador5 d5 = new Dispensador5();

        // Armar la cadena
        d100.setNext(d50);
        d50.setNext(d20);
        d20.setNext(d10);
        d10.setNext(d5);

        this.cadena = d100; // el inicio de la cadena
    }

    public void retirar(int cantidad) {
        if (cantidad % 5000 != 0) {
            System.out.println("ERROR: El monto debe ser multiplo de 5.000");
            return;
        }
        cadena.dispensar(cantidad);
    }
}
