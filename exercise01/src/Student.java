public class Student {
    private int id;
    private String name;
    private int age;

    public Student(int setId, String setName, int setAge){
        this.id = setId;
        this.name = setName;
        this.age = setAge;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getAge() {
        return age;
    }
}
