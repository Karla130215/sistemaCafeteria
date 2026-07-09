public interface Vendible {
    //En interfaces hay 3 tipos de metodos que se pueden implementar Abstractos,default

    double calcularPrecioFinal();
    default void metodoVerificar(){
        System.out.println("Verificando venta");
    }
}
