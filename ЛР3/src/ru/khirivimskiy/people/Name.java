package ru.khirivimskiy.people;

public class Name
{
    String lastName;
    String firstName;
    String patronymic;

    public Name(String firstName) { this.firstName = firstName; }

    public Name(String lastName, String firstName)
    {
        this.lastName = lastName;
        this.firstName = firstName;
    }

    public Name(String lastName, String firstName, String patronymic)
    {
        this.lastName = lastName;
        this.firstName = firstName;
        this.patronymic = patronymic;
    }

    @Override
    public String toString()
    {
        String result = "";
        if (lastName != null) result = result + lastName + " ";
        if (firstName != null) result = result + firstName + " ";
        if (patronymic != null) result = result + patronymic;
        return result.trim();
    }
}
