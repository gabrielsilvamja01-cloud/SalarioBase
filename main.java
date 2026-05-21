import java.util.ArrayList;
import java.util.Scanner;

class Funcionario {
    protected String nome;
    protected int matricula;
    protected static final double SALARIO_BASE = 2000.00;

    public Funcionario(String nome, int matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public double calcularSalario() {
        return SALARIO_BASE;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.printf("Salário Fixo: %.1f%n", SALARIO_BASE);
        System.out.printf("Extras: 0.0%n");
        System.out.printf("Salário final: %.1f%n", calcularSalario());
    }
}

class FuncionarioComissionado extends Funcionario {
    private double totalVendas;
    private double percentualComissao;

    public FuncionarioComissionado(String nome, int matricula,
                                   double totalVendas, double percentualComissao) {
        super(nome, matricula);
        this.totalVendas = totalVendas;
        this.percentualComissao = percentualComissao;
    }

    @Override
    public double calcularSalario() {
        return SALARIO_BASE + (totalVendas * percentualComissao / 100);
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.printf("Salário Fixo: %.1f%n", SALARIO_BASE);
        System.out.printf("Comissão: %.1f%n", totalVendas * percentualComissao / 100);
        System.out.printf("Salário final: %.1f%n", calcularSalario());
    }
}

class FuncionarioProducao extends Funcionario {
    private int qtdePecas;
    private double valorPeca;

    public FuncionarioProducao(String nome, int matricula,
                               int qtdePecas, double valorPeca) {
        super(nome, matricula);
        this.qtdePecas = qtdePecas;
        this.valorPeca = valorPeca;
    }

    @Override
    public double calcularSalario() {
        return SALARIO_BASE + (qtdePecas * valorPeca);
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.printf("Salário Fixo: %.1f%n", SALARIO_BASE);
        System.out.printf("Produtividade: %.1f%n", (double)(qtdePecas * valorPeca));
        System.out.printf("Salário final: %.1f%n", calcularSalario());
    }
}

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Funcionario> colaboradores = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar Funcionário Padrão");
            System.out.println("2 - Cadastrar Funcionário Comissionado");
            System.out.println("3 - Cadastrar Funcionário Produção");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("0 - Sair do Programa");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome1 = sc.nextLine();
                    System.out.print("Matrícula: ");
                    int mat1 = sc.nextInt();
                    if (mat1 < 0) { System.out.println("Matrícula inválida!"); break; }
                    colaboradores.add(new Funcionario(nome1, mat1));
                    System.out.println("Funcionário cadastrado!");
                    break;

                case 2:
                    System.out.print("Nome: ");
                    String nome2 = sc.nextLine();
                    System.out.print("Matrícula: ");
                    int mat2 = sc.nextInt();
                    if (mat2 < 0) { System.out.println("Matrícula inválida!"); break; }
                    System.out.print("Informe valor das vendas: ");
                    double vendas = sc.nextDouble();
                    if (vendas < 0) { System.out.println("Valor inválido!"); break; }
                    System.out.print("Informe comissão percentual: ");
                    double comissao = sc.nextDouble();
                    if (comissao < 0) { System.out.println("Percentual inválido!"); break; }
                    colaboradores.add(new FuncionarioComissionado(nome2, mat2, vendas, comissao));
                    System.out.println("Funcionário cadastrado!");
                    break;

                case 3:
                    System.out.print("Nome: ");
                    String nome3 = sc.nextLine();
                    System.out.print("Matrícula: ");
                    int mat3 = sc.nextInt();
                    if (mat3 < 0) { System.out.println("Matrícula inválida!"); break; }
                    System.out.print("Informe qtde de peças: ");
                    int pecas = sc.nextInt();
                    if (pecas < 0) { System.out.println("Quantidade inválida!"); break; }
                    System.out.print("Informe valor da peça: ");
                    double valorPeca = sc.nextDouble();
                    if (valorPeca < 0) { System.out.println("Valor inválido!"); break; }
                    colaboradores.add(new FuncionarioProducao(nome3, mat3, pecas, valorPeca));
                    System.out.println("Funcionário cadastrado!");
                    break;

                case 4:
                    System.out.println("\nTotal de pessoas cadastradas: " + colaboradores.size());
                    for (Funcionario f : colaboradores) {
                        System.out.println("-------------------");
                        f.exibirDados();
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}