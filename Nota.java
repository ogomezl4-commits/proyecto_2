public class Nota {

    private String carnet;
    private double nota1;
    private double nota2;
    private double nota3;
    private double promedio;

    public Nota(String carnet, double nota1, double nota2, double nota3) {

        this.carnet = carnet;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;

        this.promedio = (nota1 + nota2 + nota3) / 3;

    }

    public String getCarnet() {
        return carnet;
    }

    public double getNota1() {
        return nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public double getNota3() {
        return nota3;
    }

    public double getPromedio() {
        return promedio;
    }

}