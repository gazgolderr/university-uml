public class Employee {

	private String ssn;
	private String name;
	private String email;

    public Employee() {
        this.ssn = "";
        this.name = "";
        this.email = "";
    }

    public Employee(String name) {
        this.ssn = "";
        this.name = name;
        this.email = "";
    }

    public Employee(String name, String email) {
        this.ssn = "";
        this.name = name;
        this.email = email;
    }

    public Employee(String ssn, String name, String email) {
        this.ssn = ssn;
        this.name = name;
        this.email = email;
    }

	public String getEmail() {
		return this.email;
	}

	/**
	 * 
	 * @param email
	 */
    public void setEmail(String email) {
        this.email = email;
    }

	/**
	 * 
	 * @param name
	 */
	public void setName(String name) {
		this.name = name;
	}

    public String getName() {
        return this.name;
    }

    public String getSsn() {
        return this.ssn;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
    }

    @Override
    public String toString() {
        return this.name;
    }
}
