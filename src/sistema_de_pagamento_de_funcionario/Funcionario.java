package sistema_de_pagamento_de_funcionario;
public class Funcionario {
    protected String nome;
    protected String cpf;

    public Funcionario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public double calcularSalario() {
        return 1500.00;
    }

    public void exibirSalario() {
        System.out.println(nome + " - Salário: R$ " + calcularSalario());
    }
}