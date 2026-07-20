public class Rectangle extends Shape implements Drawable {
    //1. Fields | Properties | Attributes
    private double width;
    private double height;

    //2. Constructors
    public Rectangle(double width, double height) {
        super("Hình chữ nhật");
        this.width  = width;
        this.height = height;
    }

    //3. Methods
    //3.1. Getter/Setter
    public double getWidth() { return width; }
    public void setWidth(double width) { this.width = width; }
    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }
    //3.2. Behavior Methods
    @Override
    public double getArea() {
        return this.width * this.height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (this.width + this.height);
    }

    @Override
    public void draw() {
        System.out.printf("Đã vẽ hình chữ nhật [rộng=%.1f, cao=%.1f]\n",
                this.width, this.height);
    }
}