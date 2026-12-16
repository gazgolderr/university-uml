import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class University {

    private String name;
    private List<Faculty> faculties;
    private List<Employee> employees;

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

    public static void printFaculties(University university) {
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

    public static void listResearchAssociateProjects(ResearchAssociate researchAssociate) {
        List<Involvement> involvement = researchAssociate.getInvolvement();
        for (Involvement inv : involvement) {
            Project proj = inv.getProject();
            System.out.println("Проект: " + proj.getName());
            if (proj.isCompleted()) {
                System.out.println("Статус: завершён.");
            } else {
                int duration = proj.getDuration();
                System.out.println("Статус: активен; длительность (дни): " + duration);
            }
        }
    }

    public static void printTaughtCourses(ResearchAssociate researchAssociate) {
        String raName = researchAssociate.getName();
        List<Course> raTaughtCourses = researchAssociate.getTaughtCourses();
        System.out.println("\nЛектор: " + raName + ", к-во курсов: " + raTaughtCourses.size() + ".\n");
        for (Course course : raTaughtCourses) {
            System.out.println("Имя курса: " + course.getName());
            System.out.println("Уникальный номер: " + course.getUniqueNumber());
            System.out.println("Недельная нагрузка: " + course.getWeeklyDuration() + " часов.\n");
        }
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
        printFaculties(university);
        
        System.out.println();
        ResearchAssociate researchAssociate = new ResearchAssociate(
                "111-111",
                "Сергеев Сергей Сергеевич",
                "sss@vsu.ru"
                );

        Project proj1 = new Project("Проект 1",
                LocalDate.of(2026, 11, 11),
                LocalDate.of(2026, 12, 12));
        Project proj2 = new Project("Проект 2",
                LocalDate.of(2025, 11, 11),
                LocalDate.of(2027, 12, 12));
        researchAssociate.involveInProject(proj1, 5);
        researchAssociate.involveInProject(proj2, 55);

        List<Involvement> involvement = researchAssociate.getInvolvement();
        for (Involvement inv : involvement) {
            System.out.println(inv);
        }
        System.out.println();

        listResearchAssociateProjects(researchAssociate);
        System.out.println();
        
        Course course1 = new Course("К-1", "Курс 1", 10);
        Course course2 = new Course("К-2", "Курс 2", 30);
        Course course3 = new Course("К-3", "Курс 3", 3);

        researchAssociate.teachCourse(course1);
        researchAssociate.teachCourse(course2);
        researchAssociate.teachCourse(course3);

        printTaughtCourses(researchAssociate);
    }
}
