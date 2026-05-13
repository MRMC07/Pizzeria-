import java.util.ArrayList;
import java.util.Stack;

public class Pizza {

    // Tamaño de pizza
    private String tamano;

    // Extra queso
    private boolean extraQueso;

    // todos los ingredientes actuales en la pizza 

    private ArrayList<Ingrediente> ingredientes;

    // Aca se usa un stack para guarda el historial y así poder deshacer
    */
    private Stack<Ingrediente> historial;

    public Pizza(String tamano, boolean extraQueso) {

        this.tamano = tamano;
        this.extraQueso = extraQueso;

        ingredientes = new ArrayList<>();
        historial = new Stack<>();
    }

    // Se agregan ingrediente
    public void agregarIngrediente(Ingrediente ingrediente) {

        ingredientes.add(ingrediente);

        // Se guarda en elstack
        historial.push(ingrediente);

        System.out.println(
                ingrediente.getNombre() + " agregado."
        );
    }

    // Se deshacen los último ingrediente
    public void deshacer() {

        if (!historial.isEmpty()) {

            Ingrediente ultimo = historial.pop();

            ingredientes.remove(ultimo);

            System.out.println(
                    "Se quitó: " + ultimo.getNombre()
            );

        } else {

            System.out.println(
                    "No hay ingredientes para deshacer."
            );
        }
    }

    // Se muestra la pizza
    public void mostrarPizza() {

        System.out.println("\n===== PIZZA ACTUAL =====");

        System.out.println("Tamaño: " + tamano);

        System.out.println(
                "Extra queso: " +
                        (extraQueso ? "Sí" : "No")
        );

        System.out.println("\nIngredientes:");

        for (Ingrediente i : ingredientes) {
            System.out.println("- " + i.getNombre());
        }
    }

    public ArrayList<Ingrediente> getIngredientes() {
        return ingredientes;
    }

    public String getTamano() {
        return tamano;
    }

    public boolean isExtraQueso() {
        return extraQueso;
    }
}