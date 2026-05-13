import java.util.ArrayList;

public class Orden {

    private int id;

    private EstadoOrden estado;

    private String tamano;

    private boolean extraQueso;

    /*
     ARRAYLIST
     ------------------------
     Ingredientes esperados
    */
    private ArrayList<Ingrediente> ingredientesEsperados;

    public Orden(
            int id,
            String tamano,
            boolean extraQueso
    ) {

        this.id = id;

        this.tamano = tamano;

        this.extraQueso = extraQueso;

        estado = EstadoOrden.PENDIENTE;

        ingredientesEsperados = new ArrayList<>();
    }

    // Agregar ingrediente esperado
    public void agregarIngrediente(
            Ingrediente ingrediente
    ) {

        ingredientesEsperados.add(ingrediente);
    }

    // Mostrar orden
    public void mostrarOrden() {

        System.out.println("\n===== ORDEN ACTUAL =====");

        System.out.println("ID: " + id);

        System.out.println("Estado: " + estado);

        System.out.println("Tamaño: " + tamano);

        System.out.println(
                "Extra queso: " +
                        (extraQueso ? "Sí" : "No")
        );

        System.out.println("\nIngredientes:");

        for (Ingrediente i : ingredientesEsperados) {
            System.out.println("- " + i.getNombre());
        }
    }

    public ArrayList<Ingrediente> getIngredientes() {
        return ingredientesEsperados;
    }

    public int getId() {
        return id;
    }

    public EstadoOrden getEstado() {
        return estado;
    }

    public void setEstado(EstadoOrden estado) {
        this.estado = estado;
    }

    public String getTamano() {
        return tamano;
    }

    public boolean isExtraQueso() {
        return extraQueso;
    }
}