package org.example;

public class IsocelesRightTriangle extends RightTriangle{
    public IsocelesRightTriangle(int length) {
        super(length);
    }

    @Override
    public void getArea() {
        double isocleseseRightTriangleArea = .5 * (double)Length * (double)Length;
        System.out.printf("Area of your isocelese Right Triangle is %.2f",isocleseseRightTriangleArea);
    }

    @Override
    public void getPerimeter() {
        double isocleseRightTrianglePerimeter = (double)Length * (2 + Math.sqrt(2));
        System.out.printf("Perimeter of your isoclese Right Triangle is %.2f",isocleseRightTrianglePerimeter);
    }
}
