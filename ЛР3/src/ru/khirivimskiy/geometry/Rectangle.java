package ru.khirivimskiy.geometry;

// Класс Прямоугольник
public class Rectangle extends Figure
{
    Point topLeft;
    double width;
    double height;

    public Rectangle(Point topLeft, double width, double height)
    {
        super("Прямоугольник");
        this.topLeft = topLeft;
        this.width = width;
        this.height = height;
    }

    @Override
    public double area()
    {
        return width * height;
    }

    @Override
    public String toString()
    {
        return name + " в точке " + topLeft + " со сторонами " + width + " и " + height;
    }
}
