public class Main {
    public static void main(String[] args) {
        // Creamos un arreglo de 3 posiciones para guardar partidos
        PartidoPolitico[] listaPartidos = new PartidoPolitico[3];

        // Llenamos el arreglo con datos ficticios
        listaPartidos[0] = new PartidoPolitico("Liberal", "Siempre Adelante", "Juan", 1, 10);
        listaPartidos[1] = new PartidoPolitico("Conservador", "Tradición", "Pedro", 0, 5);
        listaPartidos[2] = new PartidoPolitico("Verde", "Vida", "Ana", 2, 8);

        // Recorremos el arreglo para mostrar la información [cite: 248]
        System.out.println("--- LISTA DE PARTIDOS POLÍTICOS ---");
        for (PartidoPolitico p : listaPartidos) {
            p.mostrarInfo();
        }
    }
}