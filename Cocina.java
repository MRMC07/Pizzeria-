import java.util.LinkedList;
import java.util.Queue;

public class Cocina {

    //Cola de las órdenes
    
    private Queue<Orden> colaOrdenes;

    public Cocina() {

        colaOrdenes = new LinkedList<>();
    }

    // Se agrega la orden
    public void agregarOrden(Orden orden) {

        colaOrdenes.add(orden);

        System.out.println(
                "Orden #" + orden.getId() + " agregada."
        );
    }

    //  Siguiente orden
    public Orden siguienteOrden() {

        return colaOrdenes.poll();
    }

    public boolean hayOrdenes() {

        return !colaOrdenes.isEmpty();
    }
}