import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {

    private List<Project> projects;
    private Course taughtCourse;

    public ResearchAssociate() {
        this.projects = new ArrayList<>();
    }

	public List<Project> getProjects() {
        return this.projects;
	}

	/**
	 * 
	 * @param course
	 */
	public void teachCourse(Course course) {
        this.taughtCourse = course;
	}

}
