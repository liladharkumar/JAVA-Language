abstract class Base{
    public Base(){
        System.out.println("mai base ka constructor hoon");
    }
    public void sayHello(){
        System.out.println("hello");
    }
    abstract public void greet();
    abstract public void greet1();
}
class child extends Base{
public void greet(){
    System.out.println("good morning");
}
public void greet1(){
    System.out.println("good night");
}
}
abstract class child1 extends Base{
    public void th(){
        System.out.println("i am good");
    }
}

public class ABSTRACT {
    public static void main(String[] args) {
        Base b= new child();
    }
    
}
