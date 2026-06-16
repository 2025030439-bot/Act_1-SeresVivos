public class Planta {
    private String tipo;
    private double tamaño;
    private int edad;

    public Planta(String tipo, double tamaño, int edad){
        this.tipo = tipo;
        this.tamaño = tamaño;
        this.edad = edad;
    }

    public void MostrarDatos(){
        System.out.println("Tipo: "+tipo);
        System.out.println("Tamaño: "+tamaño);
        System.out.println("Edad: "+edad+ " meses");
    }
}
