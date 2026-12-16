import java.util.Date;

public class Project {

	private String name;
	private Date startingDate;
	private Date endDate;

    public Project(String name, Date startingDate, Date endDate) {
        this.name = name;
        this.startingDate = startingDate;
        this.endDate = endDate;
    }

	public int getDuration() {
		// TODO - implement Project.getDuration
		throw new UnsupportedOperationException();
	}

	public boolean isCompleted() {
		// TODO - implement Project.isCompleted
		throw new UnsupportedOperationException();
	}

}
