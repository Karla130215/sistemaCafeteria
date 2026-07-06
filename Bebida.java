public class Bebida extends Producto implements Vendible{
    //Para Heredar ocupamos extends y cuando lo ponemos tenemos que
    private String tamanio;
    private String estado;


    public Bebida(String nombre, double precio, boolean disponible,String tamanio,String estado) {

        super(nombre, precio, disponible);
        this.tamanio=tamanio;
        this.estado=tamanio;
    }
    public String getTamanio(){
        return tamanio;
    }
    public void setTamanio(String tamanio){
        this.tamanio=tamanio;
    }
    public String getEstado(){
        return estado;
    }
    public void setEstado(String estado){
        this.estado=estado;
    }


    @Override
    public void mostrarInformacion() {
        // 1. Ejecuta lo que ya hacía en Producto (imprimir nombre, precio...)
        //super.mostrarInformacion();
        // 2. Agregas el comportamiento extra de una Bebida
       // System.out.println("tamanio"+tamanio+"estado:"+estado);

        System.out.println("--- DETALLE DE LA BEBIDA ---");
        System.out.println("Producto: " + getNombre()); // Usa los getters del padre si sus atributos son private
        System.out.println("Precio Total: $" + getPrecio());
        System.out.println("Disponible:"+getDisponible());
        System.out.println("Tamanio: " + getTamanio());
        System.out.println("Estado: "+getEstado());
        System.out.println("----------------------------");
    }

    @Override
    public double calcularPrecioFinal() {
        if (getNombre()=="matcha"){
            setPrecio(120.6);

        }

        return getPrecio();
    }
}
