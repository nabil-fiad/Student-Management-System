//Dip
package Class;
public class Student extends Person {

    private String department;
    private String cgpa;

    public Student(String id, String name, String department, String cgpa) {
        super(id, name);
        this.department = department;
        this.cgpa = cgpa;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getCgpa() {
        return cgpa;
    }

    public void setCgpa(String cgpa) {
        this.cgpa = cgpa;
    }
    public String getDetails() {
        return "ID: " + getId() + ", Name: " + getName()
                + ", Dept: " + department + ", CGPA: " + cgpa;
    }
}
