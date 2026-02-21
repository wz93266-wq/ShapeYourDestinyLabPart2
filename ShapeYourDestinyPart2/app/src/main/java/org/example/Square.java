package org.example;

public class Square extends Rectangle{

    public Square(int length) {
        super(length);
    }

    @Override
    public void getArea() {
        int squareArea = Length * Length;
        System.out.println("Area of your square is: " + squareArea);
    }

    @Override
    public void getPerimeter() {
        int squarePerimeter = 4 * Length;
        System.out.println("Perimeter of your square is: " + squarePerimeter);
    }
}
