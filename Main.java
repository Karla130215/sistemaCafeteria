//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Producto producto = new Producto("Matcha", 120.0, true);
        // producto.mostrarInformacion();
        //producto.mostrarInformacion1();

        // String elMensaje = producto.mostrarInformacion1();
        //System.out.println(elMensaje);

       Bebida bebida = new Bebida("matcha", 1287, false, "grande", "frio");
        //bebida.mostrarInformacion();
        //bebida.calcularPrecioFinal();
        //System.out.println("El precio es:"+bebida.calcularPrecioFinal());
        // Alimento alimento =new Alimento("refresco",20,true);
        //alimento.mostrarInformacion();
        Alimento alimento=new Alimento("Papas fritas",126,true,false,100);
        //alimento.mostrarInformacion();
        System.out.println(alimento.calcularPrecioFinal());


    }

}