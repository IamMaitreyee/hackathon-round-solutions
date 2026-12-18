package EmployeeBonusMang;

public class EmpBonuManagementMainApplication {

	public static void main(String[] args) {
		
		Manager mg = new Manager(1, "Ajay", 50000.00, "hr");
		System.out.println(mg);
		System.out.println("Bonus = " + mg.calculateBonus());	
		}
}
