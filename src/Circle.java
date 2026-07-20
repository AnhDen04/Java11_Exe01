public class Circle extends Shape implements Drawable {
    //1. Fields | Properties | Attributes
    private double radius;

    //2. Constructors
    public Circle(double radius) {
        super("Hình tròn");
        this.radius = radius;
    }

    //3. Methods
    //3.1. Getter/Setter
    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }

    //3.2. Behavior Methods
    @Override
    public double getArea() {
        return Math.PI * this.radius * this.radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * this.radius;
    }

    @Override
    public void draw() {
        System.out.printf("Đã vẽ hình tròn [bán kính=%.1f]\n", this.radius);
    }
}