package javaapplication12;

import java.util.Scanner;

class Rectangle {
    private double length;
    private double width;

    public Rectangle() {
    }

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }

    public boolean isSquare() {
        return length == width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double l = sc.nextDouble();
        double w = sc.nextDouble();
        Rectangle r = new Rectangle(l, w);
        System.out.println(r.getLength());
        System.out.println(r.getWidth());
        System.out.println(r.calculateArea());
        System.out.println(r.isSquare());
    }
}

public class JavaApplication12 {

    
    public static void main(String[] args) {
        
    }
    
}
