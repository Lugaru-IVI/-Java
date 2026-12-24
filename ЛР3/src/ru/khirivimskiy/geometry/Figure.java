package ru.khirivimskiy.geometry;

// Общий класс для всех фигур
public abstract class Figure
{
    String name;

    public Figure(String name)
    {
        this.name = name;
    }

    public abstract double area();

    @Override
    public String toString()
    {
        return name;
    }
}
