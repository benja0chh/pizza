import java.util.ArrayList;

public class Pedido {
    private String nombreCliente;
    private ArrayList<Pizza> pizzas;

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public ArrayList<Pizza> getPizzas() {
        return pizzas;
    }

    public void setPizzas(ArrayList<Pizza> pizzas) {
        this.pizzas = pizzas;
    }

    public Pedido(String nombreCliente) {

        this.nombreCliente = nombreCliente;
        this.pizzas = new ArrayList<>();


    }

    public void agregarpizza(Pizza pizza) {
        pizzas.add(pizza);
    }

    public void mostrarPedido() {
        System.out.println("Nombre Cliente:" + nombreCliente);
        for (int i = 0; i < pizzas.size(); i++) {
            pizzas.get(i).mostrarinfo();
        }
    }
}

