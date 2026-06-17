package entities;

public class Employer extends Worker{

	private Double vr;
	private Double va;
	private Double vt;
	private Double plr;
	
	public Employer() {
		
	}

	public Employer(Integer id, String name, String email, Double salary, Double vr, Double va, Double vt, Double plr) {
		super(id, name, email, salary);
		this.vr = vr;
		this.va = va;
		this.vt = vt;
		this.plr = plr;
	}

	public Double getVr() {
		return vr;
	}

	public void setVr(Double vr) {
		this.vr = vr;
	}

	public Double getVa() {
		return va;
	}

	public void setVa(Double va) {
		this.va = va;
	}

	public Double getVt() {
		return vt;
	}

	public void setVt(Double vt) {
		this.vt = vt;
	}

	public Double getPlr() {
		return plr;
	}

	public void setPlr(Double plr) {
		this.plr = plr;
	}
	
	public double total(double vr, double va, double vt, double plr) {
		double soma = vr + va + vt + plr + super.getSalary();
		return soma;
	}

	@Override
	public String toString() {
		StringBuilder bd = new StringBuilder();
		
		bd.append("ID: " + super.getId());
		bd.append(" | Nome: " + super.getName());
		bd.append(" | Email: " + super.getEmail());
		bd.append(" | Salário (Incluso benefícios): " + total(vr, va, vt, plr));
		
		return bd.toString();
	}
	
	
	
}
