package week2;
class Baby{
    String name;
    Baby(String name){
        this.name=name;
    }
}
public class ConstructorExample {
    public static void main(String[] args) {
        Baby obj= new Baby("sree");
        System.out.println(obj.name);

    }
}


/*
CONSTRUCTOR
It is a special type of method(but not a method)
no return type
name should be same as class name
It is used to initialize an object
It is called when an object is created


 TYPES
multi level
single
 */