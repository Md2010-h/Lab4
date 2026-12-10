public class Rectangle extends Shape{


    private double height;
    private double width;



    public Rectangle(){

    }

    public Rectangle(double height, double width) {
        this.height = height;
        this.width = width;
    }

    publicv double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }


    @Override
    double calculateArea() {
        return height * width;
    }

    @Override
    double calculateCircumference() {
        return 2 * height * width ;
    }




}
