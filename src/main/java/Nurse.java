public class Nurse extends Person {
    private boolean shift; //Смена (1-дневная, 0-ночная)
    // Конструктор
    public Nurse(String name, short age, String department, boolean shift)
    {
        super(name, age, department);
        this.shift = shift;
    }
    @Override
    public void PrintInfo()
    {
        System.out.print("Медработник | Имя: " + GetName() + " | Возраст: " + GetAge() + " | Отделение: " + GetDepartment());
        if(shift) System.out.println(" | Смена: дневная");
        else System.out.println(" | Смена: ночная");
    }
    // Геттеры
    public boolean GetShift()
    { return shift; }
    // Сеттеры
    public void SetShift(boolean shift)
    { this.shift = shift; }
}
