public class OrdenController {

    private Cocina cocina;

    private Orden ordenActual;

    public OrdenController(Cocina cocina) {

        this.cocina = cocina;
    }

    // Se crea la orden
    public void crearOrden(Orden orden) {

        cocina.agregarOrden(orden);
    }

    // Siguiente orden
    public void siguienteOrden() {

        ordenActual = cocina.siguienteOrden();

        if (ordenActual != null) {

            ordenActual.setEstado(
                    EstadoOrden.PREPARANDO
            );

            ordenActual.mostrarOrden();

        } else {

            System.out.println(
                    "No hay más órdenes."
            );
        }
    }

    public Orden getOrdenActual() {
        return ordenActual;
    }
}