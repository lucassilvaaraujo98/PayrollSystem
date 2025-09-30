package company;

public class ComissionEmployee extends Employee {
	private double grossSales;
	private double comissionRate;

	//CONSTRUCTOR FOR COMISSIONED EMPLOYEES
	public ComissionEmployee(String firstName, String lastName, String securityNumber, double grossSales,
			double comissionRate) {

		super(firstName, lastName, securityNumber);

		if (grossSales < 0.0) {
			throw new IllegalArgumentException("Gross Sales must be >= 0.0!");
		}

		if (comissionRate < 0.0 || comissionRate >= 1.0) {
			throw new IllegalArgumentException("Comission Rate must be > 0.0 and < 1.0");
		}

		this.grossSales = grossSales;
		this.comissionRate = comissionRate;

	}
	
	public void setGrossSales(double grossSales) {
		if (grossSales < 0.0) {
			throw new IllegalArgumentException("Gross Sales must be >= 0.0!");
		}
		this.grossSales = grossSales;
	}
	
	public void setComissionRate(double ComissionRate) {
		if (comissionRate < 0.0 || comissionRate >= 1.0) {
			throw new IllegalArgumentException("Comission Rate must be > 0.0 and < 1.0");
		}
		this.comissionRate = ComissionRate;
	}

	public double getGrossSales() {
		return grossSales;
	}
	
	public double getComissionRate() {
		return comissionRate;
	}
	
	@Override
	public double earnings() {
		return getComissionRate() * getGrossSales();
	}
	
	@Override
	public String toString() {
		return String.format("%s: %s%n%s: $%,.2f; %s: %.2f", "Comission Employee", 
				super.toString(), "Gross Sales", getGrossSales(), "Comission Rate", getComissionRate());
	}
}
