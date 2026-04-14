public class Gato extends Mascota{
    private boolean esDeInterior;
    public Gato ( String nombre, int edad, boolean esDeInterior) {
        super(nombre,edad);
        this.esDeInterior = esDeInterior;
    }
    public void hacerSonido(){
        System.out.println("hace miawww");
    }
    public void mostrarInfo(){

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        if (esDeInterior == true){
            System.out.println("¿Es el Gato de interior?");
        } else  {
            System.out.println("¿Es el Gato de exterior?");

        }
    }
}
