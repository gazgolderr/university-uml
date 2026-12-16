public class Involvement {

	private int hours;
    private Project project;
    private ResearchAssociate associate;

    public Involvement(int hours, Project project, ResearchAssociate associate) {
        this.hours = hours;
        this.project = project;
        this.associate = associate;
    }

    public Project getProject() {
        return this.project;
    }

	public ResearchAssociate getAssociate() {
        return this.associate;
	}

	public int getHours() {
		return this.hours;
	}

	public void setHours(int hours) {
		this.hours = hours;
	}

    @Override
    public String toString() {
        return this.associate + " вовлечён в проект " + this.project.getName() + 
            " на " + hours + " часов.";
    }

}
