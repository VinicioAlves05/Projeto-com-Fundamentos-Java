package entities;

public class Outsourced extends Worker{

	private Double bonificacao;
	
	public Outsourced() {
		
	}

	public Outsourced(Integer id, String name, String email, Double salary, Double bonificacao) {
		super(id, name, email, salary);
		this.bonificacao = bonificacao;
	}

	public Double getBonificacao() {
		return bonificacao;
	}

	public void setBonificacao(Double bonificacao) {
		this.bonificacao = bonificacao;
	}
	
	public double total(double bonificacao) {
		
		double soma = bonificacao + super.getSalary();
		
		return soma;
	}
	
	public String toString() {
		
		StringBuilder bd = new StringBuilder();
		
		bd.append("ID: " + super.getId());
		bd.append(" | Nome: " + super.getName());
		bd.append(" | Email: " + super.getEmail());
		bd.append(" | Salário (Incluso benefícios): " + total(bonificacao));
		
		return bd.toString();
	}
}
