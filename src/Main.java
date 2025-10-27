//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Shape shape1=new Shape();
        System.out.println(shape1);

        Shape shape2=new Shape("red",true);
        System.out.println(shape2+"\n");



        Circle s1 = new Circle();
        System.out.println(s1);
        System.out.println("Area= " + s1.getArea());
        System.out.println("Perimeter= " + s1.getPerimeter()+"\n ");

        Circle s2= new Circle(2.2, "red", false);
        System.out.println(s2);
        System.out.println("Area= " + s2.getArea());
        System.out.println("Perimeter= " + s2.getPerimeter()+"\n ");


        Rectangle r1 = new Rectangle();
        System.out.println(r1);
        System.out.println("Area= " + r1.getArea());
        System.out.println("Perimeter= " + r1.getPerimeter()+ " \n");

        Rectangle r2 = new Rectangle(2.0, 4.0);
        System.out.println(r2);
        System.out.println("Area: " + r2.getArea());
        System.out.println("Perimeter: " + r2.getPerimeter()+"\n ");

        Rectangle r3 = new Rectangle(2.0, 4.0, "blue", false);
        System.out.println(r3);
        System.out.println("Area: " + r3.getArea());
        System.out.println("Perimeter: " + r3.getPerimeter()+"\n ");


        Square sq1 = new Square(6.2);
        System.out.println(sq1);
        System.out.println("Area: " + sq1.getArea());
        System.out.println("Perimeter: " + sq1.getPerimeter()+"\n ");

        Square sq2 = new Square(3.0, "black", false);
        System.out.println(sq2);
        System.out.println("Area: " + sq2.getArea());
        System.out.println("Perimeter: " + sq2.getPerimeter()+"\n ");


    }


    //======================================Shape class======================================================
    public static class Shape {

        private String color;
        private boolean filled;

        public Shape(){
            color="green";
            filled= true;

        }

        public Shape(String color, boolean filled){
            this.color=color;
            this.filled=filled;

        }

        public void setColor(String color){
            this.color=color;
        }

        public void setFilled(boolean filled){
            this.filled=filled;
        }

        public String getColor(){
            return color;
        }
        public boolean isFilled(){
            return filled;
        }

        @Override
        public String toString() {
            return "A Shape with color of " + color + " and " + (filled ? "filled" : "not filled");
        }
    }


    //======================================Circle class======================================================
    public static class Circle extends Shape {
        private double radius;

        public Circle() {
            radius = 1.0;

        }

        public Circle(double radius) {
            this.radius = radius;
        }

        public Circle(double radius, String color, boolean filled) {
            super(color, filled);
            this.radius = radius;
        }

        public void setRadius(double radius) {
            this.radius = radius;
        }

        public double getRadius() {
            return radius;
        }

        public double getArea() {
            return Math.PI * radius * radius;
        }

        public double getPerimeter() {
            return 2 * Math.PI * radius;
        }

        @Override
        public String toString() {
            return "A Circle with radius= " + radius + ", which is a subclass of " + super.toString();
        }
    }


    //======================================Rectangle class======================================================
    public static class Rectangle extends Shape {
        private double width;
        private double length;

        public Rectangle() {
            this.width = 1.0;
            this.length = 1.0;
        }

        public Rectangle(double width, double length) {
            this.width = width;
            this.length = length;
        }

        public Rectangle(double width, double length, String color, boolean filled) {
            super(color, filled);
            this.width = width;
            this.length = length;
        }

        public void setWidth(double width){
            this.width=width;
        }
        public void setLength(double length){
            this.length=length;
        }


        public double getWidth(){
            return width;
        }

        public double getLength() {
            return length;
        }


        public double getArea() {
            return width * length;
        }

        public double getPerimeter() {
            return 2 * (width + length);
        }

        @Override
        public String toString() {
            return "A Rectangle with width= " + width + ", length= " + length + ", which is a subclass of " + super.toString();
        }
    }


    //======================================Square class======================================================
    public static class Square extends Rectangle {

        public Square() {}

        public Square(double side) {
            super(side, side);
        }

        public Square(double side, String color, boolean filled) {
            super(side, side, color, filled);
        }

        public double getSide() {
            return getWidth();
        }

        // Instead of  overriding the getArea() and getPerimeter(), i already handled the difference in the values here
        public void setSide(double side) {
            setWidth(side);
            setLength(side);

        }
        @Override
        public void setWidth(double side) {
            super.setWidth(side);
            super.setLength(side);
        }
        @Override
        public void setLength(double side) {
            super.setLength(side);
            super.setWidth(side);
        }


        @Override
        public String toString() {
            return "A Square with side=" + getSide() + ", which is a subclass of " + super.toString();
        }
    }



}