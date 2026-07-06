public class Producto {
   private String nombre;
    private double precio;
    private boolean disponible;


    //Constructor
    public  Producto(String nombre,double precio,boolean disponible){
        this.nombre=nombre;
        this.precio=precio;
        this.disponible=disponible;
    }
    //Getter
   public String getNombre(){
        return nombre;
   }
   public double getPrecio(){
        return precio;
   }
   public boolean getDisponible(){
        return disponible;
   }
   //Setters
   public void setName(String nombre){
        this.nombre=nombre;

   }
   public void setPrecio(double precio){
        this.precio=precio;
   }
   public void setDisponible(boolean disponible){
        this.disponible=disponible;
   }
   //metodo Llamado
    public void mostrarInformacion(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Precio: "+this.precio);
        System.out.println("Disponible: "+this.disponible);

    }
    public String mostrarInformacion1(){
        String mensaje ="Esta es una concatenacion"+this.nombre+"de datos"+this.precio+"valor disponible"+this.disponible;
        return mensaje;
    }


}
