
public class Main {
    public static void main(String[] args) {
        Perro perro = new Perro("Max", 5, "Labrador");
        Gato gato = new Gato("Michi", 3, true);

        System.out.println("=== PERRO ===");
        perro.mostrarInfo();
        perro.hacerSonido();

        System.out.println("\n=== GATO ===");
        gato.mostrarInfo();
        gato.hacerSonido();
    }
}

