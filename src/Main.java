public class Main {

    public static void main(String[] args) {


        Student student = new Student(18, "Aigerim", false, "MT-2504", 3.1F);

        Human human = new Employee(30, "Aidos", true, "Manager", 300000);

        IWork iwork = new Employee(28, "Dias", true, "Developer", 400000);

        student.sayHello();
        student.study();
        System.out.println(student.getType());
        student.showGroup();

        System.out.println();

        human.sayHello();
        System.out.println(human.getType());

        System.out.println();

        iwork.work();
        System.out.println("Salary: " + iwork.getSalary());
    }
}
