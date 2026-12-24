package ru.khirivimskiy.geometry;

// Класс Круг
public class Circle extends Figure
{
    Point center;
    double radius;

    public Circle(Point center, double radius)
    {
        super("Круг");
        this.center = center;
        this.radius = radius;
    }

    @Override
    public double area()
    {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString()
    {
        return name + " с центром " + center + " и радиусом " + radius;
    }
}
