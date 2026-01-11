import java.io.Serializable;

public class Student implements Serializable {

    private int id;
    private String name;
    private int age;
    private String education;
    private String course;

    public Student(int id, String name, int age, String education, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.education = education;
        this.course = course;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setEducation(String education) {
        this.education = education;
    }
    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + age + " | " + education + " | " + course;
    }
}
