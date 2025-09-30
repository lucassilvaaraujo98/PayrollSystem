package company;

public class HourlyEmployee extends Employee {

	private double wage;
	private double hours;
	
	//CONSTRUCTOR FOR EMPLOYEES THAT WORK BY THE HOUR
	public HourlyEmployee(String firstName, String lastName, String securityNumber, double wage, double hours) {
		
		super(firstName, lastName, securityNumber);
		
		if(wage < 0.0) {
			throw new IllegalArgumentException("Wage must be >= 0.0");
		}
		
		if(hours < 0.0) {
			throw new IllegalArgumentException("Hour must be >= 0.0");
		}
		
		this.wage = wage;
		this.hours = hours;
	}
	
	public void setWage(double wage) {
		//CHECK IF WAGE IS POSITIVE
		if(wage < 0.0) {
			throw new IllegalArgumentException("Wage must be >= 0.0");
		}
		this.wage = wage;
	}
	
	public void setHours(double hours) {
		//CHECK HOURS WORKED
		if(hours < 0.0 || hours > 168.0) {
			throw new IllegalArgumentException("Hour must be >= 0.0");
		}
		this.hours = hours;
	}
	
	public double getWage() {
		return wage;
	}
	
	public double getHours() {
		return hours;
	}
	
	@Override
	public double earnings() {
		//NO EXTRA HOURS
		if(getHours()<= 40) {
			return getWage() * getHours();
		}
		else
			//EXTRA HOURS
			return 40 * getWage() + (getHours() - 40) * getWage() * 1.5;
	}
	
	@Override
	public String toString() {
		return String.format("Hourly Employee: %s%n%s: $%,.2f; %s: %,.2f", super.toString(), "Hourly Wage", getWage(),
				"Hours Worked", getHours());
	}
}
