package in.vikkuit;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
	
	private EmployeeRepo empRepo;
	
	
	//@Autowired   //commented as an arg-constructor does not need autowired annotation.
	public EmployeeService(EmployeeRepo empRepo) {
		super();
		this.empRepo = empRepo;
		System.out.println("EmployeeService arg-constructor");
	}

	public void empByDept(String dept) {
		List<Employee> emps=empRepo.findBydepartment(dept);
		
		emps.forEach(e->System.out.println(e));
	}
	
	public void empByDeptAndGender(String dept, String gender) {
		List<Employee> list=empRepo.findBydepartmentAndGender(dept, gender);
		list.forEach(System.out::print);
	}

	public void empByDeptAndGenderOrSalaryGreaterThan(String string, String string2, Double i) {
		empRepo.findBydepartmentAndGenderOrSalaryGreaterThan(string, string2, i).forEach(e->System.out.println(e));
		
	}
	
	public void showAllEmp() {
		empRepo.getAllEmp().forEach(System.out::println);
	}
	
	/*
	 * public void showEmpById() {
	 * System.out.println(empRepo.getEmpById(113,"Radha")); }
	 */
	
	public void showEmpById(Integer id) {
		System.out.println(empRepo.getEmpById(id));
	}
	
	public void showEmpByDept() {
		System.out.println(empRepo.getEmpByDept("CSE"));
	}
	
	public void getEmpByDept() {
		System.out.println(empRepo.getEmpByDept("Mech"));
	}
	
	public void deleteEmpById() {
		System.out.println(empRepo.deleteEmpById(112));
	}
	
	public void deleteEmpByDept() {
		System.out.println(empRepo.deleteEmpByDept("CSE"));
	}
	
	public void insertEmp(String name, String dept, String gender, Double sal ) {
		empRepo.insertEmp(name, dept, gender, sal);
	}
}
