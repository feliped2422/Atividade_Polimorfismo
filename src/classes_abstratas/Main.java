package classes_abstratas;
public class Main {
    public static void main(String[] args) {
        Funcionario dev = new Desenvolvedor(3000.00);
        Funcionario suporte = new Suporte(2500.00);

        System.out.println("Salário final do Desenvolvedor: R$ " + dev.calcularSalarioFinal());
        System.out.println("Salário final do Suporte: R$ " + suporte.calcularSalarioFinal());
    }
}
