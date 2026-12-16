public class Course {

	private String uniqueNumber;
	private String name;
	private int weeklyDuration;

    public Course(String uniqueNumber, String name, int weeklyDuration) {
        this.uniqueNumber = uniqueNumber;
        this.name = name;
        this.weeklyDuration = weeklyDuration;
    }

    public String getName() {
        return this.name;
    }

	public String getUniqueNumber() {
        return this.uniqueNumber;
	}

	public int getWeeklyDuration() {
		return this.weeklyDuration;
	}

}
