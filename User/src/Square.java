public class Square implements Shape{
    Rectangle rectangle;

    public Square(int side) {
        this.rectangle = new Rectangle(side, side);
    }

    public void getSide(){
        rectangle.getHeight();
    }

    public int area(){
        return rectangle.area();
    }

    /*
    void setSide(int side) {
        width = side;
        height = side;
    }
    */
}
