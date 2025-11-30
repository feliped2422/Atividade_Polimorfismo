package sistema_de_pagamento_de_funcionario;
public class Main {
    public static void main(String[] args) {
        // Criando a lista de pagamento com referências do tipo Funcionario
        Funcionario[] listaDePagamento = new Funcionario[3];

        // Adicionando diferentes tipos de funcionários
        listaDePagamento[0] = new Funcionario("Carlos", "111.111.111-11");
        listaDePagamento[1] = new Gerente("Ana", "222.222.222-22");
        listaDePagamento[2] = new Programador("João", "333.333.333-33");

        // Percorrendo o array e chamando calcularSalario()
        for (Funcionario f : listaDePagamento) {
            f.exibirSalario();
        }
    }
}