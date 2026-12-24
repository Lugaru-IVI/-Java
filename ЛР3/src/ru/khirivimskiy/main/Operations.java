package ru.khirivimskiy.main;

import ru.khirivimskiy.geometry.*;
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Operations
{
    // Задание 5. Задача 5
    public static double sumLengths(Measurable... objects)
    {
        double total = 0;

        for (int i = 0; i < objects.length; i++)
        {
            total = total + objects[i].length();
        }

        return total;
    }

    // Задание 5. Задача 7
    public static Polyline combine(Polygonal... objects)
    {
        Polyline result = new Polyline();

        for (int i = 0; i < objects.length; i++)
        {
            Polyline line = objects[i].getPolygonalChain();
            Point[] points = line.getPoints();

            // Добавляем точки ломаной
            result.add(points);

            // Если ломаная замкнутая, добавляем в конец ее первую точку
            if (line instanceof ClosedPolyline && points.length > 1)
            {
                result.add(points[0]);
            }
        }

        return result;
    }

    // Задание 7. Задача 3
    public static double power(String x, String y)
    {
        return pow(parseInt(x), parseInt(y));
    }
}
