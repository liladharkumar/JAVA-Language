class Circle {
    public int radius;
    Circle(){
        System.out.println("i am nonparameeratrized constructor");
    }
    Circle(int r){
        System.out.println("i am circle peramaterized constructor");
        this.radius = r;
    }
    public Double area(){
        return Math.PI*(this.radius*this.radius);
    }   
}
class Cylinder extends Circle{
    public int height;
    
    Cylinder(int r,int h){
       super(r);
       System.out.println("i am cylender one perametrized constructor");
       this.height = h;

    }
    
    public double volume(){
    return Math.PI*this.radius*this.radius*this.height; 
    }
}

public class INHERITANCEprectices {

    public static void main(String[] args) {
        // Circle c = new Circle(23);
        Cylinder c1 = new Cylinder(12, 4);
    }
    
}
