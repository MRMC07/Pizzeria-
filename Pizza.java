import java.util.ArrayList;
import java.util.Stack;

public class Pizza {

    // Tamaño de pizza
    private String tamano;

    // Extra queso
    private boolean extraQueso;

    /*
     ARRAYLIST
     ------------------------
     Guarda todos los ingredientes
    */
    private ArrayList<Ingrediente> ingredientes;

    /*
     STACK
     ------------------------
     Guarda historial para deshacer
    */
    private Stack<Ingrediente> historial;

    public Pizza(String tamano, boolean extraQueso) {

        this.tamano = tamano;
        this.extraQueso = extraQueso;

        ingredientes = new ArrayList<>();
        historial = new Stack<>();
    }

    // Agregar ingrediente
    public void agregarIngrediente(Ingrediente ingrediente) {

        ingredientes.add(ingrediente);

        // Guardamos en stack
        historial.push(ingrediente);

        System.out.println(
                ingrediente.getNombre() + " agregado."
        );
    }

    // Deshacer último ingrediente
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

    // Mostrar pizza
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