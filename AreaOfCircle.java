import java.util.Scanner;
class AreaOfCircle {
    public static void main(String[] args) {
        try(Scanner s1= new Scanner(System.in)){
        System.out.println("Enter a Radius:");
        double r=s1.nextDouble();
        double x=3.14*r*r;
        System.out.println("Area of Circle is :"+x);
        };
    };
};
