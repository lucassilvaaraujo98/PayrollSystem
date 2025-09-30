package company;

public class BasePlusComissionEmployee extends ComissionEmployee {
	private double baseSalary;

	// CONSTRUCTOR FOR EMPLOYEE THAT EARNS A COMISSION AND A BASE SALARY
	public BasePlusComissionEmployee(String firstName, String lastName, String securityNumber, double grossSales,
			double comissionRate, double baseSalary) {

		super(firstName, lastName, securityNumber, grossSales, comissionRate);

		if (baseSalary < 0.0) {
			throw new IllegalArgumentException("Base Salary must be >= 0.0!");
		}

		this.baseSalary = baseSalary;
	}

	public void setBaseSalary(double baseSalary) {
		if (baseSalary < 0.0) {
			throw new IllegalArgumentException("Base Salary must be >= 0.0!");
		}
		this.baseSalary = baseSalary;
	}

	public double getBaseSalary() {
		return baseSalary;
	}

	// OVERRIDES THE EARNINGS METHOD ON COMISSIONEMPLOYEE
	@Override
	public double earnings() {
		return getBaseSalary() + super.earnings();
	}

	@Override
	public String toString() {
		return String.format("%s $s; %s: $%,.2f", "Base-Salaried", super.toString(), "Base Salary", getBaseSalary());
	}
}
