public class Vendedor extends Funcionario {
    
private double comissao;

public Vendedor(String nome, String cpf, double salarioBase, double comissao) {

super(nome, cpf, salarioBase);      //<--Passa os dados basicos pra classe mãe
this.comissao = comissao;           //<-- Guarda o dado extra que é comissão

}

public double getComissao() {        //<--Getter e Setter
        return this.comissao;
}

public void setComissao(double comissao) {
        this.comissao = comissao;
    }

@Override
public double calcularSalario() {
    double salarioFinal = getSalarioBase() + this.comissao;
    return salarioFinal;

}






}
