/**
 * Represents a two-dimensional rectangle defined by its width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a new rectangle with the specified width and height.
   *
   * @param width  the width of the rectangle
   * @param height the height of the rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Calculates and returns the area of this rectangle.
   *
   * @return the product of the width and height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both the width and height of this rectangle by the specified factor.
   *
   * @param factor the multiplier to apply to the dimensions
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Compares the area of this rectangle to the area of another rectangle.
   *
   * @param other the other rectangle to compare against
   * @return {@code true} if this rectangle has a strictly greater area than {@code other};
   *     {@code false} otherwise
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}