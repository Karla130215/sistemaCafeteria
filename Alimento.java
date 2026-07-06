public class Alimento extends Producto implements Vendible{
    private boolean esVegetariano;
    private int numeroCalorias;
    public Alimento(String nombre, double precio, boolean disponible,boolean esVegetariano,int numeroCalorias) {
        super(nombre, precio, disponible);
        this.esVegetariano=esVegetariano;
        this.numeroCalorias=numeroCalorias;

    }
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("esVegetariano: "+esVegetariano);
        System.out.println("numeroCalorias: "+numeroCalorias);
    }

    @Override
    public double calcularPrecioFinal() {

        return getPrecio();
    }
}
