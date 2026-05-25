public class Pizza {

    private String nombre;
    private String tamano;
    private double precio;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTamaño() {
        return tamano;
    }

    public void setTamano(String tamaño) {
        this.tamano = tamaño;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Pizza(String nombre, String tamaño, double precio) {


        this.nombre = nombre;
        this.tamano = tamano;
        this.precio = precio;
    }

        public void mostrarinfo(){
            System.out.println("nombre de pizza:" + nombre);
            System.out.println("tamano" + tamano);
            System.out.println("precio" + precio);
        }

}
