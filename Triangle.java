
package louis.question2;

/**
 *
 * @author USER
 */
public class Triangle extends Shape {
    
    private double side1;
    private double side2;
    private double side3;

    public Triangle(String color, boolean filled, double side1, double side2, double side3) {
        super(color, filled);
        // Rule 1: Sides must be positive
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            throw new InvalidShapeException("Sides must be greater than 0.");
        }
        // Rule 2: Triangle Inequality Theorem (sum of 2 sides must be > 3rd side)
        if ((side1 + side2 <= side3) || (side1 + side3 <= side2) || (side2 + side3 <= side1)) {
            throw new InvalidShapeException("Invalid sides: Violates Triangle Inequality Theorem.");
        }
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    @Override
    public double getArea() {
        // Heron's Formula for area of a triangle
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    @Override
    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be greater than 0.");
        }
        this.side1 *= factor;
        this.side2 *= factor;
        this.side3 *= factor;
    }

    @Override
    public String toString() {
        return "Triangle [Sides: " + side1 + ", " + side2 + ", " + side3 + ", " + super.toString() + "]";
    }
}

