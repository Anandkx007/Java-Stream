public class Person {

    private String name;
    private int age;

    Person(String name, int age){
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(int age) {
        this.age = age;
    }

    @Override
    public String toString(){
        return name + " - " + age;
    }
}
