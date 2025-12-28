public class Employee extends Human implements IWork, IStudy {

    private String job;
    private float salary;

    public static String company = "MyCompany";

    public Employee(int age, String name, boolean isMale, String job, float salary) {
        super(age, name, isMale);
        this.job = job;
        this.salary = salary;
    }

    @Override
    public String getType() {
        return "I am an Employee";
    }

    @Override
    public void work() {
        System.out.println(name + " works as " + job);
    }

    @Override
    public float getSalary() {
        return salary;
    }

    @Override
    public void study() {
        System.out.println(name + " is learning new skills.");
    }

    @Override
    public float getGPA() {
        return 0;
    }
}

