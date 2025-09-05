public class Dispensador100 extends DispensadorBase {
    @Override
    public void dispensar(int cantidad) {
        if (cantidad >= 100000) {
            int num = cantidad / 100000; // cuántos billetes de 100.000
            int resto = cantidad % 100000; // lo que queda por dispensar
            System.out.println("Dispensando " + num + " billete(s) de $100.000");
            pasarAlSiguiente(resto); // pasar lo que sobra al siguiente
        } else {
            pasarAlSiguiente(cantidad); // si no aplica, pasar directo
        }
    }
}
