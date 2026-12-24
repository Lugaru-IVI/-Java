package ru.khirivimskiy.basics;

public class Lab1Tasks
{
    public int charToNum(char x)
    {
        if (x < '0' || x > '9')
        {
            System.out.println("Ошибка: символ '" + x + "' не является цифрой!");
            return -1;
        }
        else { return x - '0'; }
    }
    public boolean isPositive (int x)
    {
        if (x > 0) { return true; }
        else { return false; }
    }
    public boolean isUpperCase (char x)
    {
        if (x >= 'A' && x <= 'Z') { return true; }
        else { return false; }
    }
    public boolean isDivisor (int a, int b)
    {
        return (a != 0 && b % a == 0) || (b != 0 && a % b == 0);
    }
    public int lastNumSum(int a, int b)
    {
        return (a % 10) + (b % 10);
    }
    public int abs(int x)
    {
        if (x < 0) { return -x; }
        return x;
    }
    public String makeDecision(int x, int y)
    {
        if (x > y) { return x + " > " + y; }
        else if (x < y) { return x + " < " + y; }
        else { return x + " == " + y; }
    }
    public int max3(int x, int y, int z)
    {
        int max = x;
        if (y > max) { max = y; }
        if (z > max) { max = z; }
        return max;
    }
    public int sum2(int x, int y)
    {
        int sum = x + y;
        if (sum >= 10 && sum <= 19) { return 20; }
        return sum;
    }
    public String day(int x)
    {
        switch (x)
        {
            case 1: return "понедельник";
            case 2: return "вторник";
            case 3: return "среда";
            case 4: return "четверг";
            case 5: return "пятница";
            case 6: return "суббота";
            case 7: return "воскресенье";
            default: return "это не день недели";
        }
    }
    public String reverseListNums(int x)
    {
        StringBuilder sb = new StringBuilder();
        for (int i = x; i >= 0; i--)
        {
            sb.append(i).append(" ");
        }
        return sb.toString().trim();
    }
    public String chet(int x)
    {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= x; i += 2)
        {
            sb.append(i).append(" ");
        }
        return sb.toString().trim();
    }
    public boolean equalNum(int x)
    {
        x = Math.abs(x);
        int lastDigit = x % 10;
        while (x > 0)
        {
            if (x % 10 != lastDigit) { return false; }
            x /= 10;
        }
        return true;
    }
    public void leftTriangle(int x)
    {
        for (int i = 1; i <= x; i++)
        {
            for (int j = 1; j <= i; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public void rightTriangle(int x)
    {
        for (int i = 1; i <= x; i++) {
            // Вывод пробелов
            for (int j = 1; j <= x - i; j++) {
                System.out.print(" ");
            }
            // Вывод звездочек
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            // Переход на новую строку
            System.out.println();
        }
    }
    public int findFirst(int[] arr, int x)
    {
        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] == x) { return i; }
        }
        return -1;
    }
    public int findLast(int[] arr, int x)
    {
        for (int i = arr.length - 1; i >= 0; i--)
        {
            if (arr[i] == x) { return i; }
        }
        return -1;
    }
    public int[] add(int[] arr, int x, int pos)
    {
        int[] newArr = new int[arr.length + 1];
       
        if (pos > arr.length) { pos = arr.length; }

        // Копируем элементы до позиции вставки
        for (int i = 0; i < pos; i++)
        {
            newArr[i] = arr[i];
        }
       
        // Вставляем значение x
        newArr[pos] = x;
       
        // Копируем оставшиеся элементы со сдвигом
        for (int i = pos; i < arr.length; i++)
        {
            newArr[i + 1] = arr[i];
        }
       
        return newArr;
    }
    public int[] reverseBack(int[] arr)
    {
        int[] newArr = new int[arr.length];
        for (int i = 0; i < arr.length; i++)
        {
            newArr[i] = arr[arr.length - 1 - i];
        }
        return newArr;
    }
    public int[] deleteNegative(int[] arr)
    {
        // Считаем количество неотрицательных элементов
        int count = 0;
        for (int num : arr)
        {
            if (num >= 0) { count++; }
        }
       
        // Создаем новый массив нужного размера
        int[] result = new int[count];
        int index = 0;
       
        // Заполняем его подходящими элементами
        for (int num : arr)
        {
            if (num >= 0)
            {
                result[index] = num;
                index++;
            }
        }
       
        return result;
    }
}
