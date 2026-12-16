public class Department {

	private String name;
	private String address;

    public Department(String name, String address) {
        this.name = name;
        this.address = address;
    }

	public String getAddress() {
		return this.address;
	}

    public String getName() {
        return this.name;
    }

}
