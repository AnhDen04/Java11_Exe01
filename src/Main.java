public class Main {
    public static void main(String[] args) {
        //1. Tạo mảng Shape — Upcasting
        Shape[] shapes = new Shape[2];
        shapes[0] = new Rectangle(5.0, 3.0);
        shapes[1] = new Circle(4.0);

        //2. Duyệt mảng — Runtime Polymorphism
        System.out.println("===== QUẢN LÝ HÌNH HỌC =====");
        for (int i = 0; i < shapes.length; i++) {
            System.out.println("\n--- Hình " + (i + 1) + " ---");

            //In tên, diện tích, chu vi
            shapes[i].displayInfo();

            //Gọi draw() nếu hình implement Drawable
            if (shapes[i] instanceof Drawable) {
                Drawable drawable = (Drawable) shapes[i];
                drawable.draw();
            }
        }
    }
}