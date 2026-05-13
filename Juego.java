import java.util.Scanner;

public class Juego {

    private Scanner sc = new Scanner(System.in);

    private Cocina cocina = new Cocina();

    private OrdenController controller =
            new OrdenController(cocina);

    private Pizza pizza;

    public void iniciar() {

        System.out.println("=== PIZZERIA ===");

        crearOrdenes();

        controller.siguienteOrden();

        pizza = new Pizza("Grande", true);

        menu();
    }

    // Se creana las órdenes
    public void crearOrdenes() {

        Orden o1 = new Orden(1, "Grande", true);
        o1.agregarIngrediente(
                new Topping("Pepperoni", 5)
        );
        o1.agregarIngrediente(
                new Topping("Jamon", 4)
        );

        Orden o2 = new Orden(2, "Mediana", false);
        o2.agregarIngrediente(
                new Topping("Piña", 3)
        );
        o2.agregarIngrediente(
                new Topping("Camaron", 6)
        );

        cocina.agregarOrden(o1);
        cocina.agregarOrden(o2);
    }

    // Este es el menú que se mostrara en el juego
    public void menu() {

        int opcion;

        do {

            System.out.println("\n1.Pepperoni");
            System.out.println("2.Jamon");
            System.out.println("3.Piña");
            System.out.println("4.Camaron");
            System.out.println("5.Deshacer");
            System.out.println("6.Mostrar pizza");
            System.out.println("7.Enviar pizza");
            System.out.println("8.Salir");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    pizza.agregarIngrediente(
                            new Topping(
                                    "Pepperoni",
                                    5
                            )
                    );
                    break;

                case 2:
                    pizza.agregarIngrediente(
                            new Topping(
                                    "Jamon",
                                    4
                            )
                    );
                    break;

                case 3:
                    pizza.agregarIngrediente(
                            new Topping(
                                    "Piña",
                                    3
                            )
                    );
                    break;

                case 4:
                    pizza.agregarIngrediente(
                            new Topping(
                                    "Camaron",
                                    6
                            )
                    );
                    break;

                case 5:
                    pizza.deshacer();
                    break;

                case 6:
                    pizza.mostrarPizza();
                    break;

                case 7:

                    if (compararPizza()) {

                        System.out.println(
                                "\nSiguiente orden..."
                        );

                        controller.siguienteOrden();

                        pizza =
                                new Pizza(
                                        "Grande",
                                        true
                                );

                        if (controller.getOrdenActual()
                                == null) {

                            System.out.println(
                                    "\n¡No hay más órdenes!"
                            );

                            opcion = 8;
                        }
                    }

                    break;

                case 8:
                    System.out.println("Adiós");
                    break;

                default:
                    System.out.println(
                            "Opción inválida"
                    );
            }

        } while (opcion != 8);
    }

    // Comparar pizza
    public boolean compararPizza() {

        Orden orden =
                controller.getOrdenActual();

        boolean correcta = true;

        for (Ingrediente esperado :
                orden.getIngredientes()) {

            boolean encontrado = false;

            for (Ingrediente i :
                    pizza.getIngredientes()) {

                if (i.getNombre().equals(
                        esperado.getNombre()
                )) {

                    encontrado = true;
                }
            }

            if (!encontrado) {

                System.out.println(
                        "Falta: "
                                + esperado.getNombre()
                );

                correcta = false;
            }
        }

        if (correcta) {

            System.out.println(
                    "\n¡Pizza correcta!"
            );

        } else {

            System.out.println(
                    "\nPizza incorrecta"
            );
        }

        return correcta;
    }
}