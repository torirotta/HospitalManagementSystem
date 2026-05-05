public class Nurse extends MedicalPerson implements Payable, Treatable{
    private boolean shift; //Смена (1-дневная, 0-ночная)
    // Конструктор
    public Nurse(String name, short age, String department, int salary, boolean shift)
    {
        super(name, age, department, salary);
        this.shift = shift;
    }
    @Override
    public void PrintInfo()
    {
        System.out.print("Медработник | Имя: " + GetName() + " | Возраст: " + GetAge() + " | Отделение: " + GetDepartment() + " | З/П: " + GetSalary());
        if(shift) System.out.println(" | Смена: дневная");
        else System.out.println(" | Смена: ночная");
    }
    @Override
    public void PaySalary()
    {
        System.out.println("Медработник " + name + " получает зарплату в размере " + salary);
    }
    @Override
    public void Treat()
    {
        System.out.println("Медработник " + name + " ставит капельницу");
    }
    @Override
    public double CalculateSalary()
    { return salary + ((shift) ? 0 : 100); }
    // Геттеры
    public boolean GetShift()
    { return shift; }
    // Сеттеры
    public void SetShift(boolean shift)
    { this.shift = shift; }
}
