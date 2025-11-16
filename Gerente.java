public class Gerente extends Funcionario {
    
public Gerente(String nome, String cpf, double salarioBase) {

    super(nome, cpf, salarioBase);
}


@Override
public double calcularSalario() {

    double salarioComBonus = getSalarioBase() + 2000.0;

    return salarioComBonus;
}













}
