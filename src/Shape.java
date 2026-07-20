public abstract class Shape {
    //1. Fields | Properties | Attributes
    private String name;

    //2. Constructors
    public Shape(String name) {
        this.name = name;
    }

    //3. Methods
    //3.1. Getter/Setter
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    //3.2. Abstract Methods
    public abstract double getArea();
    public abstract double getPerimeter();

    //3.3. Concrete Method — dùng chung cho mọi hình
    public void displayInfo() {
        System.out.println("Tên hình   : " + this.name);
        System.out.printf("Diện tích  : %.2f\n", this.getArea());
        System.out.printf("Chu vi     : %.2f\n", this.getPerimeter());
    }
}
