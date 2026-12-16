import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Project {

	private String name;
	private LocalDate startingDate;
	private LocalDate endDate;
    private List<Involvement> involvement;

    public Project(String name, LocalDate startingDate, LocalDate endDate) {
        this.name = name;
        this.startingDate = startingDate;
        this.endDate = endDate;
        this.involvement = new ArrayList<>();
    }

	public int getDuration() {
        long days = this.endDate.toEpochDay() - this.startingDate.toEpochDay();
        return (int) days;
	}

	public boolean isCompleted() {
        return LocalDate.now().isAfter(this.endDate);
	}

    public void addInvolvement(Involvement inv) {
        this.involvement.add(inv);
    }

    public List<Involvement> getInvolvement() {
        return this.involvement;
    }

    public List<ResearchAssociate> getInvolvedAssociates() {
        List<ResearchAssociate> list = new ArrayList<>();
        for (Involvement inv : involvement) {
            list.add(inv.getAssociate());
        }
        return list;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

	public LocalDate getStartingDate() {
        return this.startingDate;
    }

    public void setStartingDate(LocalDate startingDate) {
        this.startingDate = startingDate;
    }

	public LocalDate getEndDate() {
        return this.endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
