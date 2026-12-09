/**
 * A rectangle class.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructor of a rectangle.
     *
     * @param w width
     * @param h height
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Calculates the area of this rectangle.
     *
     * @return area of rectangle
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle.
     *
     * @param factor scale factor
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Compares the area of this rectangle with another rectangle.
     *
     * @param other another rectangle object
     * @return whether this rectangle is larger
     */
    public boolean isLargerThan(Rectangle other) {
        if (area() > other.area()) {
            return true;
        } else {
            return false;
        }
    }
}
