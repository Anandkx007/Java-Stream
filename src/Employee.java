public class Employee {

    private String name;
    private double salary;
    private String dept;

    Employee(String name, double salary, String dept){
        this.dept = dept;
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public String getDept() {
        return dept;
    }

    public String getName() {
        return name;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString(){
        return name + " - " + salary;
    }
}
