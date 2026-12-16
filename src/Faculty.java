import java.util.ArrayList;
import java.util.List;

public class Faculty {

	private String name;
    private Employee dean;
    private List<Department> departments;

    public Faculty(String name) {
        this.name = name;
    }
    public Faculty(String name, Employee dean) {
        this.name = name;
        this.dean = dean;
    }

    public String getName() {
        return this.name;
    }

	public Employee getDean() {
        return this.dean;
	}

	public List<Department> getDepartments() {
        return this.departments;
	}

    public void setDean(Employee dean) {
        this.dean = dean;
    }

    public void addDepartment(Department dep) {
        departments.add(dep);
    }

    @Override
    public String toString() {
        if (this.dean != null) {
            String deanData = this.dean.getName() + "; " + this.dean.getEmail() + ":" + this.dean.getSsn() + ".";
            return "Факультет: " + this.name + ", декан: " + deanData;
        }
        return "Факультет: " + this.name + ", декан: null";
    }
}
