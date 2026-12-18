package EmployeeBonusMang;

public class Employee {
	
	int empId;
	String empName;
	double basicSalary;
	
	public Employee() {
		
	}

	public Employee(int empId, String empName, double basicSalary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.basicSalary = basicSalary;
	}

	public double calculateBonus() {
	    return basicSalary  * 5 / 100;
	   
	}
	
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", basicSalary=" + basicSalary + "]";
	}
	
	
	

}
