public class TesteHeranca {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa("Fulano", "987.654.321-00", 35);
        Funcionario funcionario = new Funcionario("Ciclano", "123.456.789-00", 28, 3000.0, "Analista de Sistemas");
        Gerente gerente = new Gerente("Beltrano", "111.222.333-44", 40, 8000.0, "Gerente de Projetos", "P&D");

        System.out.println("Dados da Pessoa:");
        pessoa.exibirDadosBasicos();
        System.out.println("\nDados do Funcionário:");
        funcionario.exibirDadosBasicos();
        System.out.println("\nDados do Gerente:");
        gerente.exibirDadosBasicos();

        System.out.println("\nSalário Anual funcionário: R$" + funcionario.calcularSalarioAnual());
        System.out.println("Salário Anual Gerente: R$" + gerente.calcularSalarioAnual());

    }
}
