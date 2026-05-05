public abstract class MedicalPerson extends Person {
    protected String department;
    protected int salary;
    // Конструктор
    public MedicalPerson(String name, short age, String department, int salary)
    {
        super(name, age);
        this.department = department;
        this.salary = salary;
    }
    @Override
    public void PrintInfo()
    {
        System.out.println("Работник больницы | Имя: " + name + " | Возраст: " + age  + " | Отделение: " + department);
    }
    // Геттеры
    public String GetDepartment()
    { return department; }
    public int GetSalary()
    { return salary; }
    // Сеттеры
    public void SetDepartment(String department)
    { this.department = department; }
    public void SetSalary(int salary)
    { this.salary = salary; }
}
