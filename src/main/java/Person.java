import java.io.Serializable;

public abstract class Person implements Serializable {
    protected String name;
    protected short age;
    // Конструктор
    public Person(String name, short age)
    {
        this.name = name;
        this.age = age;
    }

    public void PrintInfo()
    {
        System.out.println("Человек | Имя: " + name + " | Возраст: " + age);
    }
    // Геттеры
    public String GetName()
    { return name; }
    public short GetAge()
    { return age; }
    // Сеттеры
    public void SetName(String name)
    { this.name = name; }
    public void SetAge(short age)
    { this.age = age; }
}
