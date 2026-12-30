package week2;

class Student {
    int id;
    String name;

    public Student(int id, String name) {    /* ctrl ->generate ctrl+click+enter*/
        this.id = id;
        this.name = name;
    }
}

public class StudentEx {
    public static void main(String[] args) {
        Student obj = new Student(20, "sree");
        System.out.println(obj.id);
        System.out.println(obj.name);
    }
}
