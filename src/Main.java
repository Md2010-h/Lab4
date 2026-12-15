//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.


Scanner input = new Scanner(System.in);

            System.out.println("Enter the radius");
            double radius = input.nextDouble();
            Circle c1 = new Circle(radius);

            System.out.println("Circle object 1");
            System.out.println("The area of circle: "+c1.calculateArea());
            System.out.println("The Circumference of circle: "+c1.calculateCircumference());
            System.out.println();

            Circle c2 = new Circle();
            c2.setRadius(4);
            System.out.println("Circle object 2");
            System.out.println("The area of circle: " + c2.calculateArea());
            System.out.println("The Circumference of circle: "+c2.calculateCircumference());
            System.out.println();

            Circle c3 = new Circle(13);


            System.out.println("Circle object 3");
            System.out.println("The area of circle: " + c3.calculateArea());
            System.out.println("The Circumference of circle: "+c3.calculateCircumference());
            System.out.println();



            System.out.println("Rectangle");
            System.out.println("Rectangle object 1");
            Rectangle r1 = new Rectangle();
            r1.setWidth(55);
            r1.setHeight(63);

            System.out.println("The area of rectangle: "+ r1.calculateArea());
            System.out.println("The Circumference of rectangle" + r1.calculateCircumference());
            System.out.println();


            Rectangle r2 = new Rectangle(4,6);
            System.out.println("Rectangle object 2");
            System.out.println("The area of rectangle: "+r2.calculateArea());
            System.out.println("The Circumference of rectangle" +r2.calculateCircumference());
            System.out.println();


            Rectangle r3 = new Rectangle();
            System.out.println("Rectangle object 3");
            r3.setHeight(68);
            r3.setWidth(60);
            System.out.println("The Circumference of rectangle: " + r3.calculateCircumference());
            System.out.println("The area of rectangle: "+ r3.calculateArea());
            System.out.println();




            System.out.println("Triangle");

            Triangle t1 = new Triangle(55,6);
            System.out.println("Triangle object 1");
            System.out.println("The area of triangle: "+ t1.calculateArea());
            System.out.println("The Circumference of triangle: " + t1.calculateCircumference());




            Triangle t2 = new Triangle(5,5);

            System.out.println();
            System.out.println("Triangle object t2");
            System.out.println("The area of triangle: "+ t2.calculateArea());
            System.out.println("The Circumference of triangle: " +t2.calculateCircumference());


            Triangle t3 = new Triangle();
            System.out.println();
            System.out.println("Triangle object 3");
            t3.setBase(5);
            t3.setHeight(4);
            System.out.println("The area of triangle: "+ t3.calculateArea());
            System.out.println( "The Circumference of triangle: " +t3.calculateCircumference());


            System.out.println();
            System.out.println("Triangle object ");
            System.out.println("Enter the height");
            double height = input.nextDouble();
            System.out.println("Enter the base");
            double base = input.nextDouble();

            Triangle t4 = new Triangle(height,base);
            System.out.println("The area of triangle: "+ t4.calculateArea());
            System.out.println("The Circumference of triangle: " +t4.calculateCircumference());


}
