package ru.khirivimskiy.people;

public class Person
{
    Name name;
    int height;
    Person father; // Новое поле

    // Конструктор без отца
    public Person(Name name, int height)
    {
        this.name = name;
        this.height = height;
        this.father = null;
    }

    // Конструктор с отцом
    public Person(Name name, int height, Person father)
    {
        this.name = name;
        this.height = height;
        this.father = father;
    }

    @Override
    public String toString()
    {
        // Если отец задан, проверяем фамилию и отчество
        if (father != null)
        {
            // Если у нас нет фамилии, берем фамилию отца
            if (this.name.lastName == null && father.name.lastName != null)
            {
                this.name.lastName = father.name.lastName;
            }
            // Если у нас нет отчества, берем имя отца + "ович"
            if (this.name.patronymic == null && father.name.firstName != null)
            {
                this.name.patronymic = father.name.firstName + "ович";
            }
        }
        return name.toString() + ", рост: " + height;
    }
}
