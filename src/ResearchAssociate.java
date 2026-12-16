import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {

    private final int MAX_WEEKLY_DURATION = 20;
    private List<Project> projects;
    private List<Course> taughtCourses;

    public ResearchAssociate() {
        super();
        this.projects = new ArrayList<>();
        this.taughtCourses = new ArrayList<>();
    }
    
    public ResearchAssociate(String ssn, String name, String email) {
        super(ssn, name, email);
        this.projects = new ArrayList<>();
        this.taughtCourses = new ArrayList<>();
    }

	public List<Project> getProjects() {
        return this.projects;
	}

	/**
	 * 
	 * @param project
	 */
    public void addProject(Project project) {
        this.projects.add(project);
    }

	/**
	 * 
	 * @param course
	 */
	public void teachCourse(Course course) {
        if (course.getWeeklyDuration() > MAX_WEEKLY_DURATION) {
            System.out.println("Нет часов для выделения под курсы; пропускаем добавление курса " + course.getName() + ".");
        } else {
            System.out.println("Добавлен курс: " + course.getName() + ".");
            this.taughtCourses.add(course);
        }
	}

    public List<Course> getTaughtCourses() {
        return this.taughtCourses;
    }
}
