public class Main {
    
public static void main(String[] args) {

System.out.println("### Iniciando Teste do Trabalho 02 ###");
System.out.println();

    Funcionario gerente = new Gerente("Ana Silva", "111.222.333-44", 5000.0);

    Funcionario vendedor = new Vendedor("Bruno Costa", "555.666.777-88", 1500.0, 400.0);

    System.out.println("--- Teste da Herança (mostrarInfo()) ---");

    gerente.mostrarInfo();
    System.out.println();

    vendedor.mostrarInfo();
    System.out.println();

    System.out.println("--- Teste do Polimorfismo (calcularSalario()) ---");
     
    double salarioGerente = gerente.calcularSalario();
        System.out.println("Salário Final do Gerente: R$" + salarioGerente);

        double salarioVendedor = vendedor.calcularSalario();
        System.out.println("Salário Final do Vendedor: R$" + salarioVendedor);

        System.out.println();

        System.out.println("### Fim do Teste do Trabalho 02 ###");

}


}





















