package ru.khirivimskiy.geometry;

// Класс Ломаная из ЛР2
public class Polyline implements Measurable, Polygonal
{
    Point[] points;

    // Конструктор без параметров
    public Polyline()
    {
        this.points = new Point[0];
    }

    // Конструктор с параметрами
    public Polyline(Point... points)
    {
        this.points = points;
    }

    // Метод добавления новых точек
    public void add(Point... newPoints)
    {
        // Создаем новый массив, который вместит старые и новые точки
        Point[] newArr = new Point[this.points.length + newPoints.length];

        // Копируем старые точки
        for (int i = 0; i < this.points.length; i++)
        {
            newArr[i] = this.points[i];
        }

        // Добавляем новые точки
        for (int i = 0; i < newPoints.length; i++)
        {
            newArr[this.points.length + i] = newPoints[i];
        }

        this.points = newArr;
    }

    public Point[] getPoints()
    {
        return points;
    }

    // Метод расчета длины
    @Override
    public double length()
    {
        double totalLength = 0;

        for (int i = 0; i < points.length - 1; i++)
        {
            totalLength = totalLength + points[i].distanceTo(points[i + 1]);
        }

        return totalLength;
    }

    @Override
    public Polyline getPolygonalChain()
    {
        return this;
    }

    @Override
    public String toString()
    {
        String result = "Линия [";
        for (int i = 0; i < points.length; i++)
        {
            result = result + points[i].toString();
            if (i < points.length - 1)
            {
                result = result + ",";
            }
        }
        return result + "]";
    }

    // Сравнение ломаных
    @Override
    public boolean equals(Object obj)
    {
        if (!(obj instanceof Polyline)) return false;

        Polyline other = (Polyline) obj;

        if (points.length != other.points.length) return false;

        for (int i = 0; i < points.length; i++)
        {
            if (!points[i].equals(other.points[i]))
            {
                return false;
            }
        }

        return true;
    }

    @Override
    public int hashCode()
    {
        int result = 0;

        for (int i = 0; i < points.length; i++)
        {
            result = 31 * result + points[i].hashCode();
        }

        return result;
    }
}
