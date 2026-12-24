package ru.khirivimskiy.geometry;

// Замкнутая ломаная
public class ClosedPolyline extends Polyline
{
    public ClosedPolyline(Point... points)
    {
        super(points);
    }

    // Прибавляем расстояние от последней точки до первой
    @Override
    public double length()
    {
        if (points.length < 2) return 0;

        double totalLength = super.length();
        totalLength = totalLength + points[points.length - 1].distanceTo(points[0]);
        return totalLength;
    }
}
