package ru.khirivimskiy.geometry;

// Класс Линия (отрезок)
public class Line implements Measurable, Polygonal
{
    Point start;
    Point end;

    public Line(Point start, Point end)
    {
        this.start = start;
        this.end = end;
    }

    @Override
    public double length()
    {
        return start.distanceTo(end);
    }

    @Override
    public Polyline getPolygonalChain()
    {
        return new Polyline(start, end);
    }

    @Override
    public String toString()
    {
        return "Линия от " + start + " до " + end;
    }
}
