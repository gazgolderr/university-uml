import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {

    private List<Involvement> involvedProjects;
    private List<Course> taughtCourses;

    public ResearchAssociate() {
        super();
        this.involvedProjects = new ArrayList<>();
        this.taughtCourses = new ArrayList<>();
    }
    
    public ResearchAssociate(String ssn, String name, String email) {
        super(ssn, name, email);
        this.involvedProjects = new ArrayList<>();
        this.taughtCourses = new ArrayList<>();
    }

	public List<Involvement> getInvolvement() {
        return this.involvedProjects;
	}

	/**
	 * 
	 * @param project
	 */
    public void involveInProject(Project project, int hours) {
        Involvement inv = new Involvement(hours, project, this);
        this.involvedProjects.add(inv);
        project.addInvolvement(inv);
    }

	/**
	 * 
	 * @param course
	 */
	public void teachCourse(Course course) {
        if (course.getWeeklyDuration() > 20) {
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
