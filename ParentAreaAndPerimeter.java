import java.util.Scanner;

class ParentArea {
    protected double parentSideLength;

    public void setParentSideLength(double childSideLength) {
        this.parentSideLength = 2 * childSideLength;
    }

    public double parentArea() {
        return parentSideLength * parentSideLength;
    }

    public double parentPerimeter() {
        return 4 * parentSideLength;
    }

}

class ChildSquareArea extends ParentArea {

    public double childSideLength;

    public void childArea(double chilSquaredArea) {
        childSideLength = Math.sqrt(chilSquaredArea);

        setParentSideLength(childSideLength);

    }

    public double getChildSideLength() {
        return childSideLength;
    }
}

public class ParentAreaAndPerimeter {
    public static void main(String[] args) {
        ChildSquareArea obj = new ChildSquareArea();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter child square area");

        double chArea = sc.nextDouble();
        sc.close();
        obj.childArea(chArea);

        System.out.println("Child Side : " + obj.getChildSideLength());
        System.out.println("Parent Side Area: " + obj.parentArea());
        System.out.println("Parent Perimeter: " + obj.parentPerimeter());

    }
}
