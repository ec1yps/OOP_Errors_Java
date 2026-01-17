public class Rectangle implements Shape{
    /*
    int width;
    int height;

    int area() {
        return width * height;
    }
    */

    private int width;
    private int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int area(){
        return width * height;
    }
}
