package ru.khirivimskiy.main;

import java.util.NoSuchElementException;
import java.util.Scanner;
import ru.khirivimskiy.geometry.*;
import ru.khirivimskiy.tree.Node;
import ru.khirivimskiy.people.*;
import ru.khirivimskiy.basics.Lab1Tasks;

public class Main
{
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args)
    {
        // Если переданы аргументы командной строки, выполняем задачу 7.3
        if (args.length > 0)
        {
            if (args.length != 2)
            {
                System.out.println("Укажите два целых числа: X Y");
                return;
            }
            try
            {
                System.out.println("Результат: " + Operations.power(args[0], args[1]));
            }
            catch (NumberFormatException e)
            {
                System.out.println("Ошибка: X и Y должны быть целыми числами типа int!");
            }
            return;
        }

        try
        {
            while (true)
            {
                System.out.println("\n========== ЛАБОРАТОРНАЯ РАБОТА №3 ==========");
                System.out.println("1. Квадрат и сторона квадрата");
                System.out.println("2. Бинарное дерево");
                System.out.println("3. Замкнутая ломаная");
                System.out.println("4. Фигуры");
                System.out.println("5. Измерение длины и объединение ломаных");
                System.out.println("6. Сравнение ломаных");
                System.out.println("7. Возведение в степень");
                System.out.println("8. Клонирование точки");
                System.out.println("9. Классы Имя и Человек из ЛР2 (пакеты)");
                System.out.println("10. Методы из ЛР1 (пакеты)");
                System.out.println("0. Выход");

                int choice = readInt("Выберите задание: ", 0, 10);
                switch (choice)
                {
                    case 1: task1(); break;
                    case 2: task2(); break;
                    case 3: task3(); break;
                    case 4: task4(); break;
                    case 5: task5(); break;
                    case 6: task6(); break;
                    case 7: task7(); break;
                    case 8: task8(); break;
                    case 9: previousLab(); break;
                    case 10: previousLab1(); break;
                    case 0: return;
                    default: System.out.println("Такого задания нет!");
                }
            }
        }
        catch (NoSuchElementException e)
        {
            System.out.println("\nВвод завершен.");
        }
    }

    // Ввод целого числа с проверкой типа и диапазона
    private static int readInt(String message, int min, int max)
    {
        while (true)
        {
            System.out.print(message);
            String text = scanner.nextLine().trim();

            try
            {
                int number = Integer.parseInt(text);

                if (number >= min && number <= max)
                {
                    return number;
                }

                System.out.println("Введите число от " + min + " до " + max + ".");
            }
            catch (NumberFormatException e)
            {
                System.out.println("Ошибка! Введите целое число типа int.");
            }
        }
    }

    // Ввод любого целого числа типа int
    private static int readInt(String message)
    {
        return readInt(message, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    // Ввод количества элементов
    private static int readCount(String message)
    {
        return readInt(message, 0, 1000);
    }

    // Ввод вещественного числа в допустимом диапазоне
    private static double readPositiveDouble(String message)
    {
        while (true)
        {
            System.out.print(message);
            String text = scanner.nextLine().trim().replace(',', '.');

            try
            {
                double number = Double.parseDouble(text);

                if (number > 0 && number <= 1000000)
                {
                    return number;
                }

                System.out.println("Введите число больше 0 и не больше 1000000.");
            }
            catch (NumberFormatException e)
            {
                System.out.println("Ошибка! Введите вещественное число.");
            }
        }
    }

    // Ввод непустой строки
    private static String readText(String message)
    {
        System.out.print(message);
        String text = scanner.nextLine().trim();

        while (text.isEmpty())
        {
            System.out.print("Введите непустую строку: ");
            text = scanner.nextLine().trim();
        }

        return text;
    }

    private static Point readPoint(String message)
    {
        System.out.println(message);
        int x = readInt("X (-1000000...1000000): ", -1000000, 1000000);
        int y = readInt("Y (-1000000...1000000): ", -1000000, 1000000);
        return new Point(x, y);
    }

    private static Point[] readPoints()
    {
        int count = readCount("Количество точек (0–1000): ");
        Point[] points = new Point[count];
        for (int i = 0; i < count; i++)
            points[i] = readPoint("Точка " + (i + 1));
        return points;
    }

    // Верхняя граница стороны при вводе (нижнюю проверяет класс Square)
    private static int readSquareSide(String message)
    {
        int side = readInt(message);

        while (side > 1000000)
        {
            System.out.println("Сторона не должна превышать 1000000.");
            side = readInt(message);
        }

        return side;
    }

    private static Square readSquare()
    {
        Point point = readPoint("Левый верхний угол квадрата");
        while (true)
        {
            try
            {
                // Верхнюю границу проверяем при вводе, нижнюю — в конструкторе
                return new Square(point, readSquareSide("Сторона квадрата (1–1000000): "));
            }
            catch (IllegalArgumentException e)
            {
                System.out.println("Ошибка создания квадрата: " + e.getMessage());
            }
        }
    }

    private static Triangle readTriangle()
    {
        Point a = readPoint("Вершина A");
        Point b = readPoint("Вершина B");
        Point c = readPoint("Вершина C");
        return new Triangle(a, b, c);
    }

    // Задание 1. Задача 3
    private static void task1()
    {
        Square square = readSquare();
        System.out.println(square);

        Polyline chain = square.getPolygonalChain();
        System.out.println("Ломаная: " + chain);
        System.out.printf("Начальная длина: %.2f%n", chain.length());

        Point target = readPoint("Новые координаты последней вершины");
        Point[] points = chain.getPoints();
        Point last = points[points.length - 1];
        last.setX(target.getX());
        last.setY(target.getY());

        System.out.println("После сдвига: " + chain);
        System.out.printf("Новая длина: %.2f%n", chain.length());
        System.out.println("Квадрат не изменился: " + square);

        while (true)
        {
            try
            {
                // Значения меньше 1 проверяет метод setSide()
                square.setSide(readSquareSide("Введите новую сторону квадрата (1–1000000): "));
                System.out.println("Новая сторона: " + square.getSide());
                System.out.println(square);
                break;
            }
            catch (IllegalArgumentException e)
            {
                System.out.println("Ошибка изменения стороны: " + e.getMessage());
                System.out.println("Старая сторона сохранена: " + square.getSide());
            }
        }
    }

    // Задание 2. Задача 4
    private static void task2()
    {
        Node tree = new Node();
        int count = readCount("Количество чисел (0–1000): ");
        for (int i = 0; i < count; i++)
            tree.add(readInt("Число " + (i + 1) + ": "));

        System.out.println("Дерево (симметричный обход): " + tree);

        while (true)
        {
            System.out.println("1 — добавить; 2 — найти; 3 — удалить; 4 — вывести; 0 — назад");
            switch (readInt("Действие: ", 0, 4))
            {
                case 1:
                    tree.add(readInt("Добавляемое число: "));
                    System.out.println("Дерево: " + tree);
                    break;
                case 2:
                    System.out.println("Число найдено: " + tree.contains(readInt("Искомое число: ")));
                    break;
                case 3:
                    System.out.println("Число удалено: " + tree.remove(readInt("Удаляемое число: ")));
                    System.out.println("Дерево: " + tree);
                    break;
                case 4:
                    System.out.println("Дерево: " + tree);
                    break;
                case 0: return;
                default: System.out.println("Неизвестное действие.");
            }
        }
    }

    // Задание 3. Задача 2
    private static void task3()
    {
        Point[] points = readPoints();
        Polyline open = new Polyline(points);
        Polyline closed = new ClosedPolyline(points);
        System.out.println("Обычная ломаная: " + open);
        System.out.printf("Длина обычной: %.2f%n", open.length());
        System.out.println("Замкнутая ломаная: " + closed);
        System.out.printf("Длина замкнутой: %.2f%n", closed.length());
    }

    // Задание 4. Задача 4
    private static void task4()
    {
        Circle circle = new Circle(readPoint("Центр круга"), readPositiveDouble("Радиус (0 < r <= 1000000): "));
        Square square = readSquare();
        Rectangle rect = new Rectangle(readPoint("Левый верхний угол прямоугольника"),
            readPositiveDouble("Ширина (0 < a <= 1000000): "), readPositiveDouble("Высота (0 < b <= 1000000): "));
        Triangle triangle = readTriangle();

        // Вызов метода area() зависит от реального типа фигуры
        Figure[] figures = {circle, square, rect, triangle};
        for (Figure figure : figures)
            System.out.printf("%s. Площадь: %.2f%n", figure, figure.area());
    }

    // Задание 5. Задачи 5 и 7
    private static void task5()
    {
        Line line = new Line(readPoint("Начало отрезка"), readPoint("Конец отрезка"));
        System.out.println("Введите точки ломаной:");
        Polyline polyline = new Polyline(readPoints());

        System.out.printf("Длина отрезка: %.2f%n", line.length());
        System.out.printf("Длина ломаной: %.2f%n", polyline.length());
        System.out.printf("Сумма длин: %.2f%n", Operations.sumLengths(line, polyline));

        Square square = readSquare();
        Triangle triangle = readTriangle();

        Polyline combined = Operations.combine(line, polyline, square, triangle);
        System.out.println("Объединение: " + combined);
        System.out.printf("Длина объединенной ломаной: %.2f%n", combined.length());
    }

    // Задание 6. Задача 4
    private static void task6()
    {
        System.out.println("Первая ломаная:");
        Polyline first = new Polyline(readPoints());
        System.out.println("Вторая ломаная:");
        Polyline second = new Polyline(readPoints());

        System.out.println("Первая: " + first);
        System.out.println("Вторая: " + second);
        System.out.println("Ломаные равны: " + first.equals(second));
    }

    // Задание 7. Задача 3: альтернативный ввод с клавиатуры
    private static void task7()
    {
        // Вводим целые числа, затем передаем их в метод в виде строк
        String x = "" + readInt("Введите X: ");
        String y = "" + readInt("Введите Y: ");

        System.out.println("Результат: " + Operations.power(x, y));
    }

    // Задание 8. Задача 4
    private static void task8()
    {
        Point original = readPoint("Исходная точка");
        Point copy = original.clone();

        System.out.println("Оригинал: " + original);
        System.out.println("Клон: " + copy);
        System.out.println("Координаты равны: " + original.equals(copy));
        System.out.println("Это один объект: " + (original == copy));

        Point target = readPoint("Новые координаты клона");
        copy.setX(target.getX());
        copy.setY(target.getY());
        System.out.println("Оригинал после изменения клона: " + original);
        System.out.println("Клон после изменения: " + copy);
    }

    // Задание 7. Задачи 1 и 2: использование классов из другого пакета
    private static void previousLab()
    {
        Name fatherName = new Name(readText("Фамилия отца: "), readText("Имя отца: "));
        Person father = new Person(fatherName, readInt("Рост отца: ", 1, Integer.MAX_VALUE));

        Name childName = new Name(readText("Имя ребенка: "));
        Person child = new Person(childName, readInt("Рост ребенка: ", 1, Integer.MAX_VALUE), father);

        System.out.println("Отец: " + father);
        System.out.println("Ребенок: " + child);
    }

    // Задание 7. Используем класс из первой лабораторной работы
    private static void previousLab1()
    {
        Lab1Tasks lab = new Lab1Tasks();

        int x = readInt("Введите первое целое число: ");
        int y = readInt("Введите второе целое число: ");

        System.out.println("Есть ли позитив (" + x + "): " + lab.isPositive(x));
        System.out.println("Строка сравнения: " + lab.makeDecision(x, y));
    }
}
