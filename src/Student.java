public final class Student extends Human implements IStudy {

    private String group;
    private final float GPA;

    public Student(int age, String name, boolean isMale, String group, float GPA) {
        super(age, name, isMale);
        this.group = group;
        this.GPA = GPA;
    }

    @Override
    public String getType() {
        return "I am a Student";
    }

    @Override
    public void study() {
        System.out.println(name + " is studying.");
    }

    @Override
    public float getGPA() {
        return GPA;
    }

    public final void showGroup() {   // final method
        System.out.println("Group: " + group);
    }
}


