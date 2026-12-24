package ru.khirivimskiy.geometry;

// Класс Точка
public class Point implements Cloneable
{
    int x;
    int y;

    // Конструктор
    public Point(int x, int y)
    {
        this.x = x;
        this.y = y;
    }

    // Геттеры и сеттеры
    public int getX() { return x; }
    public int getY() { return y; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }

    // Расстояние между двумя точками
    public double distanceTo(Point other)
    {
        double dx = (double) other.x - x;
        double dy = (double) other.y - y;
        return Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
    }

    @Override
    public String toString()
    {
        return "{" + x + ";" + y + "}";
    }

    // Сравнение координат точек
    @Override
    public boolean equals(Object obj)
    {
        if (!(obj instanceof Point)) return false;

        Point other = (Point) obj;
        return x == other.x && y == other.y;
    }

    @Override
    public int hashCode()
    {
        return 31 * x + y;
    }

    // Клонирование точки
    @Override
    public Point clone()
    {
        return new Point(x, y);
    }
}
