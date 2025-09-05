
public class Dispensador10 extends DispensadorBase {
    @Override
    public void dispensar(int cantidad) {
        if (cantidad >= 10000) {
            int num = cantidad / 10000;
            int resto = cantidad % 10000;
            System.out.println("Dispensando " + num + " billete(s) de $10.000");
            pasarAlSiguiente(resto);
        } else {
            pasarAlSiguiente(cantidad);
        }
    }
}
