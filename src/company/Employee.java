package company;

public abstract class Employee {

	public void setSecurityNumber(String securityNumber) {
		this.securityNumber = securityNumber;
	}

	private String firstName;
	private String lastName;
	private String securityNumber;

	// CONSTRUCTOR FOR ALL EMPLOYEES
	public Employee(String firstName, String lastName, String securityNumber) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.securityNumber = securityNumber;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getSecurityNumber() {
		return securityNumber;
	}

	public String toString() {
		return String.format("%s %s%nSocial Security Number: %s", getFirstName(), getLastName(), getSecurityNumber());
	}

	public abstract double earnings();
}
