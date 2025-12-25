abstract class pen {
    abstract void write();
   abstract void refill();
}
class Fountainpen extends pen {
    void write(){
        System.out.println("write");
    }
    void refill(){
        System.out.println("refill");
    }
    void chengeNib(){
        System.out.println("change the nib");
    }
}
class monkey{
    void jump(){
        System.out.println("jumping....");
    }
    void bite(){
        System.out.println("biting....");
    }
}
interface basicAnimal{
    void eat();
    void sleep();

    
}
class human extends monkey implements basicAnimal{
    void speak(){
        System.out.println("hello sir!..");
    }
    public void eat(){
        System.out.println("eating....");
    }
    public void sleep(){
        System.out.println("sleeping....");
    }
}
public class prectices11 {
    public static void main(String[] args){
        Fountainpen pen = new Fountainpen();
        pen.chengeNib();

        human krish = new human();
        krish.sleep();

        monkey m1 = new human();
        
    }

    
}
