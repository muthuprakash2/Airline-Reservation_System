package Airlines;

public class Passenger {
    private String name;
    private int age;
    private String contact;

    public Passenger(String name, int age, String contact) {
        this.name = name;
        this.age = age;
        this.contact = contact;
    }

    public String getName() {
    	return name;
    	}
    
    public int getAge() { 
    	return age;
    	}
    
    public String getContact() {
    	return contact; 
    	}

    @Override
    public String toString() {
        return name + " (Age: " + age + ", Contact: " + contact + ")";
    }
}
