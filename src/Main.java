public class Main {
    public static void main(String[] args) {
        // Create Triangle Objects
        Triangle triangle = new Triangle();
        System.out.println(triangle); // It is calling toString() method here

        Triangle equilateralTriangle = new Triangle(2);
        System.out.println("\n" + equilateralTriangle);

        Triangle isoscelesTriangle = new Triangle(2,4);
        System.out.println("\n" + isoscelesTriangle);

        Triangle scaleneTriangle = new Triangle(3,4,5);
        System.out.println("\n" + scaleneTriangle);

        Triangle copyTriangle = new Triangle(equilateralTriangle);
        System.out.println("\n" + copyTriangle);

        System.out.println("\nCount: " + triangle.objectCount());

        System.out.println("Perimeter: " + triangle.perimeter());
        // ==OR==
        // double perimeter = triangle.perimeter();
        // System.out.println(perimeter);


    }
}