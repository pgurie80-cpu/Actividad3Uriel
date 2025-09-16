import java.util.ArrayList;
import java.util.Scanner;

// Clase base Producto
class Producto {
    protected String nombre;
    protected double costoRenta;
    protected int dias;
    protected boolean rentado;

    public Producto(String nombre, double costoRenta, int dias, boolean rentado) {
        this.nombre = nombre;
        this.costoRenta = costoRenta;
        this.dias = dias;
        this.rentado = rentado;
    }

    public String getNombre() {
        return nombre;
    }

    public double getCostoRenta() {
        return costoRenta;
    }

    public int getDias() {
        return dias;
    }

    public boolean isRentado() {
        return rentado;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCostoRenta(double costoRenta) {
        this.costoRenta = costoRenta;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public void setRentado(boolean rentado) {
        this.rentado = rentado;
    }

    public String toString() {
        return "Nombre: " + nombre + ", Costo: $" + costoRenta + ", Días: " + dias + ", Rentado: " + (rentado ? "Sí" : "No");
    }
}

// Clase derivada Pelicula
class Pelicula extends Producto {
    private String genero;
    private int anio;

    public Pelicula(String nombre, double costoRenta, int dias, boolean rentado, String genero, int anio) {
        super(nombre, costoRenta, dias, rentado);
        this.genero = genero;
        this.anio = anio;
    }

    public String getGenero() {
        return genero;
    }

    public int getAnio() {
        return anio;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String toString() {
        return super.toString() + ", Género: " + genero + ", Año: " + anio;
    }
}

// Clase derivada Videojuego
class Videojuego extends Producto {
    private String estilo;
    private String plataforma;

    public Videojuego(String nombre, double costoRenta, int dias, boolean rentado, String estilo, String plataforma) {
        super(nombre, costoRenta, dias, rentado);
        this.estilo = estilo;
        this.plataforma = plataforma;
    }

    public String getEstilo() {
        return estilo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String toString() {
        return super.toString() + ", Estilo: " + estilo + ", Plataforma: " + plataforma;
    }
}

// Clase principal
public class Videoclub {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pelicula> peliculas = new ArrayList<>();
        ArrayList<Videojuego> videojuegos = new ArrayList<>();

        // Datos predefinidos
        peliculas.add(new Pelicula("SpiderMan", 80, 5, true, "Accion", 2021));
        peliculas.add(new Pelicula("Transformers", 50, 10, true, "Accion", 2017));
        videojuegos.add(new Videojuego("EA FC 25", 200, 21, true, "Deportes", "XBOX SERIES S"));
        videojuegos.add(new Videojuego("Red Dead Redemption 2", 300, 30, false, "Aventura", "Xbox One"));

        String opcion;

        do {
            System.out.println("\nMENÚ DE OPCIONES:");
            System.out.println("T: Mostrar todos los productos");
            System.out.println("P: Mostrar solo películas");
            System.out.println("V: Mostrar solo videojuegos");
            System.out.println("S: Checar si una película está rentada");
            System.out.println("J: Verificar si un videojuego está rentado");
            System.out.println("C: Cantidad de películas rentadas");
            System.out.println("X: Cantidad de videojuegos con plataforma Xbox One");
            System.out.println("U: Salir del programa");
            System.out.print("Selecciona una opción: ");
            opcion = sc.nextLine().toUpperCase();

            switch (opcion) {
                case "T":
                    System.out.println("\nTODOS LOS PRODUCTOS:");
                    for (Pelicula p : peliculas) {
                        System.out.println(p);
                    }
                    for (Videojuego v : videojuegos) {
                        System.out.println(v);
                    }
                    break;

                case "P":
                    System.out.println("\nPELÍCULAS:");
                    for (Pelicula p : peliculas) {
                        System.out.println(p);
                    }
                    break;

                case "V":
                    System.out.println("\nVIDEOJUEGOS:");
                    for (Videojuego v : videojuegos) {
                        System.out.println(v);
                    }
                    break;

                case "S":
                    System.out.print("Ingresa el nombre de la película: ");
                    String nombreP = sc.nextLine();
                    boolean encontradaP = false;
                    for (Pelicula p : peliculas) {
                        if (p.getNombre().equalsIgnoreCase(nombreP)) {
                            encontradaP = true;
                            System.out.println("La película " + (p.isRentado() ? "está rentada." : "NO está rentada."));
                            break;
                        }
                    }
                    if (!encontradaP) {
                        System.out.println("Película no encontrada.");
                    }
                    break;

                case "J":
                    System.out.print("Ingresa el nombre del videojuego: ");
                    String nombreV = sc.nextLine();
                    boolean encontradoV = false;
                    for (Videojuego v : videojuegos) {
                        if (v.getNombre().equalsIgnoreCase(nombreV)) {
                            encontradoV = true;
                            System.out.println("El videojuego " + (v.isRentado() ? "está rentado." : "NO está rentado."));
                            break;
                        }
                    }
                    if (!encontradoV) {
                        System.out.println("Videojuego no encontrado.");
                    }
                    break;

                case "C":
                    int rentadas = 0;
                    for (Pelicula p : peliculas) {
                        if (p.isRentado()) {
                            rentadas++;
                        }
                    }
                    System.out.println("Películas rentadas: " + rentadas);
                    break;

                case "X":
                    int xboxCount = 0;
                    for (Videojuego v : videojuegos) {
                        if (v.getPlataforma().equalsIgnoreCase("Xbox One")) {
                            xboxCount++;
                        }
                    }
                    System.out.println("Videojuegos en Xbox One: " + xboxCount);
                    break;

                case "U":
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida. Intenta nuevamente.");
            }

        } while (!opcion.equals("U"));

        sc.close();
    }
}
