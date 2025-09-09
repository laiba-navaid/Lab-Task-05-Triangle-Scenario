class Triangle {
    int count = 0; // declare + initialize to count how many triangles are made
    double sideA;
    double sideB;
    double sideC;

    //Default Constructor (Initialization) (Basic Triangle)
    Triangle() {
        sideA = 1;
        sideB = 1;
        sideC = 1;

        count++;
    }

    //One Parametrized Constructor (Equilateral Triangle)
    Triangle(double x) { // x is the value of sideA, sideB, sideC
        this.sideA = x;
        this.sideB = x;
        this.sideC = x;

        count++;
    }

    //Two Parametrized Constructor (Isosceles Triangle)
    Triangle(double x, double y) { // x is the value of sideA,sideB while y is the value of sideC
        this.sideA = x;
        this.sideB = x;
        this.sideC = y; // we can also change the values for ex; sideA=x, sideC=x, sideB=y.

        count++;
    }

    //Three Parametrized Constructor (Scalene Triangle)
    Triangle(double x, double y, double z) { // x is sideA, y is sideB, z is sideC
        this.sideA = x;
        this.sideB = y;
        this.sideC = z;

        count++;
    }

    //Copy Constructor
    Triangle(Triangle other){
        this.sideA = other.sideA;
        this.sideB = other.sideB;
        this.sideC = other.sideC;
    }

    // Getters
    public double getSideA() {
        return sideA;
    }

    public double getSideB() {
        return sideB;
    }

    public double getSideC() {
        return sideC;
    }

    // Setters
    public void setSideA(double sideA) {
        this.sideA = sideA;
    }

    public void setSideB(double sideB) {
        this.sideB = sideB;
    }

    public void setSideC(double sideC) {
        this.sideC = sideC;
    }

    public int  objectCount(){
        return count;
    }

    public double perimeter(){
        return sideA + sideB + sideC;
    }

    public boolean RightAngleTriangle() {
        if (sideA > sideB && sideA > sideC) { // checking if sideA is the longest side
            double a = sideA;
            if (a * a == sideB * sideB + sideC * sideC) { // Pythagorean Theorem: (Longest)^2 = (other1)^2 + (other2)^2 : H^2 = P^2 + B^2
                return true;
            }
        } else if (sideB > sideA && sideB > sideC) { // checking if sideB is the longest
            double b = sideB;
            if (b * b == sideA * sideA + sideC * sideC) { // Pythagorean Theorem
                return true;
            }
        } else if (sideC > sideA && sideC > sideB) { // checking if the sideC is the longest
            double c = sideC;
            if (c * c == sideB * sideB + sideA * sideA) { // Pythagorean Theorem
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Side A:" + sideA + "\nSide B:" + sideB + "\nSide C:" + sideC + "\nCount Of Triangle:" + count + "\nIs Right Angle Triangle?:" + RightAngleTriangle() ;
    }

}
