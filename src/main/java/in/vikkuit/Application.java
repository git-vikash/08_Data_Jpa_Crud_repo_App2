package in.vikkuit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(Application.class, args);
		EmployeeService es=run.getBean(EmployeeService.class);
		//es.empByDept("CSE");
		
		//es.empByDeptAndGenderOrSalaryGreaterThan("Mech", "Female",123d);
		//es.showAllEmp();
		es.showEmpById(114);
		//es.getEmpByDept();
		//es.deleteEmpById();
		//es.deleteEmpByDept();
		es.insertEmp("vira", "CSE", "Male", 125.80);
	
	}

}
