package ru.khirivimskiy.geometry;

// Класс Квадрат
public class Square extends Figure implements Polygonal
{
    private Point topLeft;
    private int side;

    // Конструктор с точкой и стороной
    public Square(Point topLeft, int side)
    {
        super("Квадрат");
        this.topLeft = topLeft;
        setSide(side);
    }

    // Конструктор с координатами и стороной
    public Square(int x, int y, int side)
    {
        this(new Point(x, y), side);
    }

    // Геттер и сеттер стороны
    public int getSide() { return side; }

    public void setSide(int side)
    {
        if (side <= 0)
        {
            throw new IllegalArgumentException("Сторона квадрата должна быть больше нуля!");
        }

        this.side = side;
    }

    // Расчет площади
    @Override
    public double area()
    {
        return (double) side * side;
    }

    // Создаем ломаную по углам квадрата
    @Override
    public Polyline getPolygonalChain()
    {
        int x = topLeft.getX();
        int y = topLeft.getY();

        Point[] points = new Point[]
        {
            new Point(x, y),
            new Point(x + side, y),
            new Point(x + side, y - side),
            new Point(x, y - side)
        };

        return new ClosedPolyline(points);
    }

    @Override
    public String toString()
    {
        return name + " в точке " + topLeft + " со стороной " + side;
    }
}
