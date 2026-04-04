import java.io.Serializable;

public class Person implements Serializable {
    private String name;
    private short age;
    private String department;
    // Конструктор
    public Person(String name, short age, String department)
    {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    public void PrintInfo()
    {
        System.out.println("Человек | Имя: " + name + " | Возраст: " + age + " | Отделение: " + department);
    }
    // Геттеры
    public String GetName()
    { return name; }
    public short GetAge()
    { return age; }
    public String GetDepartment()
    { return department; }
    // Сеттеры
    public void SetName(String name)
    { this.name = name; }
    public void SetAge(short age)
    { this.age = age; }
    public void SetDepartment(String department)
    { this.department = department; }
}
