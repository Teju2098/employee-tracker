package crud.employee_tracker.repositories;

import crud.employee_tracker.models.Employee;
import crud.employee_tracker.models.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Employee, Long> {
}
