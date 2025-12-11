import java.util.Scanner;

public class Line_Comparison {
    public static void main(String[] args){
        System.out.println("Welcome to the Line Comparison Program\n");

        //Length Calculation
        Line l1 = new Line(getPoint(), getPoint());
        double lenL1 = l1.calculateLength();
        System.out.println("The Length is " + lenL1);
        Line l2 = new Line(getPoint(), getPoint());
        double lenL2 = l2.calculateLength();
        System.out.println("The Length is " + lenL2);
        l2.calculateLength();

        //Checking equality of two lines
        l1.checkEqual(l1, l2);

        //Comparign Lengths
        if(lenL1>lenL2){
            System.out.println("Line1 is greater than Line2");
        }
        else if(lenL1<lenL2){
            System.out.println("Line1 is smaller than Line2");
        }
        else {
            System.out.println("Both the lines are equal");
        }

        //Using equals and compare
        System.out.println("\nUsing equals and comapare\n");
        l1.compareLine(l2);
        l1.checkEquality(l2);
    }

    public static Point getPoint(){
        Scanner ip = new Scanner(System.in);
        System.out.println("Enter x-coordinate");
        double x=ip.nextDouble();
        System.out.println("Enter y-coordinate");
        double y=ip.nextDouble();
        return new Point(x,y);
    }
}
