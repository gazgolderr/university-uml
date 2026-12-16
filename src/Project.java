import java.time.LocalDate;

public class Project {

	private String name;
	private LocalDate startingDate;
	private LocalDate endDate;

    public Project(String name, LocalDate startingDate, LocalDate endDate) {
        this.name = name;
        this.startingDate = startingDate;
        this.endDate = endDate;
    }

	public int getDuration() {
        long days = this.endDate.toEpochDay() - this.startingDate.toEpochDay();
        return (int) days;
	}

	public boolean isCompleted() {
        return LocalDate.now().isAfter(this.endDate);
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
