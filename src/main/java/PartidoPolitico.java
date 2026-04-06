public class PartidoPolitico {
    // Atributos solicitados en tu ejercicio
    String nombre, eslogan, presidente, secretario, tesorero, pais;
    int numPresidentes, numGobernadores, numAlcaldes, numConcejales, numCongresistas;

    // Constructor: sirve para llenar los datos al crear el objeto
    public PartidoPolitico(String nombre, String eslogan, String presidente, int nPres, int nGob) {
        this.nombre = nombre;
        this.eslogan = eslogan;
        this.presidente = presidente;
        this.numPresidentes = nPres;
        this.numGobernadores = nGob;
    }

    // Método para mostrar la información
    public void mostrarInfo() {
        System.out.println("Partido: " + nombre + " | Presidente: " + presidente + " | Electos: " + numPresidentes);
    }
}