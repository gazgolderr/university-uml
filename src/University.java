import java.util.ArrayList;
import java.util.List;

public class University {

    private String name;
    private List<Faculty> faculties;

    public University() {
        this.faculties = new ArrayList<>();
    }
    public University(String name) {
        this.faculties = new ArrayList<>();
        this.name = name;
    }

	/**
	 * 
	 * @param name
	 */
	public Faculty getFaculty(String name) {
        for (Faculty faculty : this.faculties) {
            if (faculty.getName().equals(name)) {
                return faculty;
            }
        }
        return null;
	}

    public List<Faculty> getFaculties() {
        return this.faculties;
    }

	public int getEmployeeCount() {
        int count = 0;
        for (Faculty faculty : this.faculties) {
            if (faculty.getDean() != null) {
                ++count;
            }
        }
        return count;
	}

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addFaculty(Faculty fac) {
        this.faculties.add(fac);
    }

    public static void main(String[] args) {
        University university = new University("ВГУ");

        Faculty csf = new Faculty("ФКН");
        university.addFaculty(csf);
        Employee csfDean = new Employee("777-777", "Александр Абрамович Крыловецкий", "cs@vsu.ru");
        csf.setDean(csfDean);

        /* Output */
        System.out.println("Университет: " + university.getName() + 
                ", число сотрудников: " + university.getEmployeeCount());
        int facCount = 0;
        for (Faculty fac : university.getFaculties()) {
            ++facCount;
            String facName = fac.getName();

            Employee dean = fac.getDean();
            String ssn = dean.getSsn();
            String deanName = dean.getName();
            String deanEmail = dean.getEmail();

            System.out.println("Факультет №" + facCount + ":" + facName);
            System.out.println("Декан: " + deanName + ", e-mail: " + deanEmail + ", SSN: " + ssn);
        }
    }
}
