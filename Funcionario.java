public class Funcionario {

    
//ATributos    
private String nome;
private String cpf;
private double salarioBase;     //<--Double aq pois permite decimais

public Funcionario(String nome, String cpf, double salarioBase) {

    this.nome = nome;
    this.cpf = cpf;
    this.salarioBase = salarioBase;
}

//Metodo mostra dados basicos funcionarios
//o metodo é void ele só faz algo e não devolve valor

public void mostrarInfo() {
System.out.println("--- Informações do Funcionário ---");
System.out.println("Nome: " + this.nome);
System.out.println("CPF: " + this.cpf);
System.out.println("Salário Base: R$" + this.salarioBase);
}

public double calcularSalario() {       //<-- Método para calcular o salário.
                                        //<-- metodo double pois devolve um numero double usando a palavra return
        return this.salarioBase;

}

    public String getNome() {
       return this.nome;
    }        

public void setNome(String nome) {
        this.nome = nome;
}

    public String getCpf() {
        return this.cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }    

    public double getSalarioBase() {
        return this.salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }







}
