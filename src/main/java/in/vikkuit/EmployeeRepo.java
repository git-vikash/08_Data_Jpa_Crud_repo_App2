package in.vikkuit;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface EmployeeRepo extends CrudRepository<Employee, Integer> {
	
	public List<Employee> findBydepartment(String dept);
	
	public List<Employee> findBydepartmentAndGender(String dept,String gender);
	
	public List<Employee> findBydepartmentAndGenderOrSalaryGreaterThan(String string, String string2, Double i);
	
	@Query("from Employee")
	public List<Employee> getAllEmp();
	
	
	@Query("from Employee where Id=:id") public Employee
	getEmpById(@Param("id")Integer id);
	
	@Modifying
	@Transactional
	@Query("insert into Employee(name,department,gender,salary) values(:name,:dept,:gender,:sal)")
	public void insertEmp(String name, String dept, String gender, Double sal);
			 
	
	/*
	 * @Query("FROM Employee WHERE name=?2 and id = ?1") public Employee
	 * getEmpById(Integer id,String n);
	 */
	 
	
	
	/*
	 * @Query("from Employee where name=:n and id=:id") public Employee
	 * getEmpById(Integer id,String n);
	 */
	 
	 
	
	@Query(value = "select * from Employee where department=:dept",nativeQuery = true)
	public Employee getEmpByDept(String dept);
	
	@Modifying
	@Transactional
	@Query("delete from Employee where Id=:eid")
	public Integer deleteEmpById(Integer eid);
	
	@Modifying
	@Transactional
	@Query("delete from Employee where department=:dept")
	public Integer deleteEmpByDept(String dept);
}
