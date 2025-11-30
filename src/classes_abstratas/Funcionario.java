package classes_abstratas;
public abstract class Funcionario {
    protected double salarioBase;

    public Funcionario(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    // Método abstrato que será implementado pelas subclasses
    public abstract double calcularSalarioFinal();
}