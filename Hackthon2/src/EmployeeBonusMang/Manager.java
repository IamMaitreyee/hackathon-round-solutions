package EmployeeBonusMang;

public class Manager extends Employee {

	String department;

	public Manager() {

	}

	public Manager(int empId, String empName, double basicSalary, String department) {
		super(empId, empName, basicSalary);
		this.department = department;
	}

	@Override
	public double calculateBonus() {
		return basicSalary * 10 / 100;
		
	}

	@Override
	public String toString() {
		return "Manager [empId=" + empId + ", empName=" + empName + ", basicSalary=" + basicSalary + ", department="
				+ department + "]";
	}
	

}
