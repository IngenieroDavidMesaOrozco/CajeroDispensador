public abstract class DispensadorBase implements Dispensador {
    protected Dispensador next; // referencia al siguiente manejador

    @Override
    public void setNext(Dispensador dispensador) {
        this.next = dispensador;
    }

    // Método auxiliar para pasar al siguiente en la cadena
    protected void pasarAlSiguiente(int cantidad) {
        if (next != null) {
            next.dispensar(cantidad);
        } else if (cantidad > 0) {
            System.out.println("No se puede dispensar el monto restante: $" + cantidad);
        }
    }
}
