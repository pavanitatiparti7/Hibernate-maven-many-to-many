import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class EmployeeService {

    // 1️ CREATE or INSERT 
	    public void saveOrUpdateEmployee(EmployeeEntity emp) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.saveOrUpdate(emp);  // insert if new, update if exists
            tx.commit();
            System.out.println("Employee saved/updated: " + emp);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // 2️ READ employee by ID
    public EmployeeEntity getEmployee(int empId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(EmployeeEntity.class, empId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 3️ READ all employees
    public List<EmployeeEntity> getAllEmployees() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from EmployeeEntity", EmployeeEntity.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // 4️ DELETE employee by ID
    public void deleteEmployee(int empId) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            EmployeeEntity emp = session.get(EmployeeEntity.class, empId);
            if (emp != null) {
                session.delete(emp);
                System.out.println("Employee deleted: " + emp);
            } else {
                System.out.println("Employee not found with ID: " + empId);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // 5️ Assign project to employee (many-to-many)
    public void assignProject(EmployeeEntity emp, ProjectEntity project) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            EmployeeEntity managedEmp = session.get(EmployeeEntity.class, emp.getEmpId());
            if (managedEmp == null) {
                managedEmp = emp;
                session.save(managedEmp);
            }

            ProjectEntity managedProject = session.get(ProjectEntity.class, project.getProjectid());
            if (managedProject == null) {
                managedProject = project;
                session.save(managedProject);
            }

            managedEmp.getProjects().add(managedProject);
            session.saveOrUpdate(managedEmp);

            tx.commit();
            System.out.println("Project assigned: " + project.getProjectName() + " to " + emp.getEmpId());
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
