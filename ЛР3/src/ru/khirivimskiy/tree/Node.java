package ru.khirivimskiy.tree;

// Класс Узел бинарного дерева
public class Node
{
    Integer value;
    Node parent;
    Node left;
    Node right;

    // Пустой узел
    public Node()
    {
        value = null;
    }

    // Метод добавления значения
    public void add(int number)
    {
        // Если узел пустой, записываем в него значение
        if (value == null)
        {
            value = number;
        }
        else if (number <= value)
        {
            // Создаем левого потомка, если его еще нет
            if (left == null)
            {
                left = new Node();
                left.parent = this;
            }
            left.add(number);
        }
        else
        {
            // Создаем правого потомка, если его еще нет
            if (right == null)
            {
                right = new Node();
                right.parent = this;
            }
            right.add(number);
        }
    }

    // Метод поиска числа
    public boolean contains(int number)
    {
        if (value == null) return false;
        if (number == value) return true;

        if (number < value && left != null)
        {
            return left.contains(number);
        }

        if (number > value && right != null)
        {
            return right.contains(number);
        }

        return false;
    }

    // Метод удаления числа
    public boolean remove(int number)
    {
        if (value == null) return false;

        // Сначала ищем узел с нужным значением
        if (number < value)
        {
            if (left == null) return false;
            return left.remove(number);
        }

        if (number > value)
        {
            if (right == null) return false;
            return right.remove(number);
        }

        // 1. У узла два потомка
        if (left != null && right != null)
        {
            // Ищем максимальное значение в левом поддереве
            Node max = left;
            while (max.right != null)
            {
                max = max.right;
            }

            // Заменяем значение и удаляем его старый узел
            value = max.value;
            left.remove(value);
        }
        // 2. У узла один потомок
        else if (left != null || right != null)
        {
            Node child;
            if (left != null)
            {
                child = left;
            }
            else
            {
                child = right;
            }

            // Переносим данные потомка в текущий узел
            value = child.value;
            left = child.left;
            right = child.right;

            if (left != null) left.parent = this;
            if (right != null) right.parent = this;
        }
        // 3. У узла нет потомков
        else
        {
            // Если это корень, просто делаем его пустым
            if (parent == null)
            {
                value = null;
            }
            else if (parent.left == this)
            {
                parent.left = null;
            }
            else
            {
                parent.right = null;
            }
        }

        return true;
    }

    // Симметричный обход: левый потомок, узел, правый потомок
    @Override
    public String toString()
    {
        if (value == null) return "";

        String result = "";

        if (left != null)
        {
            result = result + left.toString() + " ";
        }

        result = result + value;

        if (right != null)
        {
            result = result + " " + right.toString();
        }

        return result;
    }
}
