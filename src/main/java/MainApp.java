import java.util.List;

public class MainApp {

	public static void main(String[] args) {

		EmployeeService service = new EmployeeService();
		EmployeeEntity emp1 = new EmployeeEntity();
		emp1.setEmpName("Ramesh Kumar");
		emp1.setSal(55000);
		service.saveOrUpdateEmployee(emp1);

		EmployeeEntity emp2 = new EmployeeEntity();
		emp2.setEmpName("Sita Devi");
		emp2.setSal(60000);
		service.saveOrUpdateEmployee(emp2);

		// 2. ASSIGN PROJECTS
		ProjectEntity p1 = new ProjectEntity();
		p1.setProjectName("Banking App");
		ProjectEntity p2 = new ProjectEntity();
		p2.setProjectName("E-Commerce App");

		service.assignProject(emp1, p1);
		service.assignProject(emp1, p2);

		// 3️ READ employee by ID
		EmployeeEntity e = service.getEmployee(emp1.getEmpId());
		System.out.println("Fetched employee: " + e);

		// 4️ READ all employees
		List<EmployeeEntity> allEmps = service.getAllEmployees();
		System.out.println("All employees: " + allEmps);

		// 5️ UPDATE employee
		e.setSal(58000);
		service.saveOrUpdateEmployee(e);

		// 6️ DELETE employee
		service.deleteEmployee(emp2.getEmpId());

		System.out.println("CRUD operations completed successfully.");
	}
}
