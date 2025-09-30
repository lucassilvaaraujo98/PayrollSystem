package company;

public class SalariedEmployee extends Employee{
	
	private double weeklySalary;
	
	//CONSTRUCTOR FOR SALARIED EMPLOYEES
	public SalariedEmployee(String firstName, String lastName, String securityNumber, double weeklySalary) {
		
		//FROM SUPERCLASS EMPLOYEE
		super(firstName, lastName, securityNumber);
		
		if(weeklySalary < 0.0) {
			//CHECK IF SALARY IS A POSITIVE NUMBER
			throw new IllegalArgumentException("Weekly Salary must be >= 0.0");
		}
		
		this.weeklySalary = weeklySalary;
	}

	public void setWeeklySalary(double weeklySalary) {
		//CHECK IF SALARY IS A POSITIVE NUMBER
		if(weeklySalary < 0.0) {
			throw new IllegalArgumentException("Weekly Salary must be >= 0.0");
		}
		this.weeklySalary = weeklySalary;
	}
	
	public double getWeeklySalary() {
		return weeklySalary;
	}
	
	//WILL OVERRIDE THE EARNINGS METHOD FOR EMPLOYEE CLASS
	@Override
	public double earnings() {
		return getWeeklySalary();
	}
	
	
	@Override
	public String toString() {
		return String.format("Salaried Employee: %s%n%s: $%,.2f", super.toString(), "Weekly Salary", getWeeklySalary());
	}
}
