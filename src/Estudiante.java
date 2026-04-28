public class Estudiante {

    //Atributos
    private String name;
    private  double n1;
    private  double n2;
    private  double n3;
    private double promedio;

    //Constructor


    public Estudiante(String nombre, double n1, double n2, double n3, double promedio) {
        this.name = nombre;
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
        this.promedio = promedio;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getN1() {
        return n1;
    }

    public void setN1(double n1) {
        this.n1 = n1;
    }

    public double getN2() {
        return n2;
    }

    public void setN2(double n2) {
        this.n2 = n2;
    }

    public double getN3() {
        return n3;
    }

    public void setN3(double n3) {
        this.n3 = n3;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }
}
