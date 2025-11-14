class Rectangle{
    double length;
    double width;

    Rectangle(double length, double width){
        this.length = length;
        this.width  = width;
    }

    double calculateArea(){
        return length*width;
    }
}
public class Act5 {
    public static  void main(String [] args){
        Rectangle rect1 = new Rectangle(3.3, 5.8);
        System.out.println("The area of the rectangle 1: " + rect1.calculateArea());

        Rectangle rect2 = new Rectangle(12.3, 3.3);
        System.out.println("The area of the rectangle 2: " + rect2.calculateArea());

    }
}
