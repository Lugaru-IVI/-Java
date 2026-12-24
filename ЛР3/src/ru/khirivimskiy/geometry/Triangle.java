package ru.khirivimskiy.geometry;

// Класс Треугольник
public class Triangle extends Figure implements Polygonal
{
    Point a;
    Point b;
    Point c;

    public Triangle(Point a, Point b, Point c)
    {
        super("Треугольник");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Расчет площади по координатам трех вершин
    @Override
    public double area()
    {
        double x1 = a.getX();
        double y1 = a.getY();
        double x2 = b.getX();
        double y2 = b.getY();
        double x3 = c.getX();
        double y3 = c.getY();

        return Math.abs((x2 - x1) * (y3 - y1) - (y2 - y1) * (x3 - x1)) / 2;
    }

    @Override
    public Polyline getPolygonalChain()
    {
        return new ClosedPolyline(a, b, c);
    }

    @Override
    public String toString()
    {
        return name + " с вершинами " + a + ", " + b + ", " + c;
    }
}
