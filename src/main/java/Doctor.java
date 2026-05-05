public class Doctor extends MedicalPerson implements Payable, Treatable {
    private String specialization;
    private short experience;
    // Конструктор
    public Doctor(String name, short age, String department, int salary, String specialization, short experience)
    {
        super(name, age, department, salary);
        this.specialization = specialization;
        this.experience = experience;
    }
    @Override
    public void PrintInfo()
    {
        System.out.println("Доктор | Имя: " + GetName() + " | Возраст: " + GetAge() + " | Отделение: " + GetDepartment() + " | Специализация: " + specialization + " | Опыт: " + experience + " | З/П: " + GetSalary());
    }
    @Override
    public void PaySalary()
    {
        System.out.println("Доктор " + name + " получает зарплату в размере " + salary);
    }
    @Override
    public void Treat()
    {
        System.out.println("Доктор " + name + " лечит пациента");
    }
    @Override
    public double CalculateSalary()
    { return salary + (experience*100); }
    // Геттеры
    public String GetSpecialization()
    { return specialization; }
    public short GetExperience()
    { return experience; }
    // Сеттеры
    public void SetSpecialization(String specialization)
    { this.specialization = specialization; }
    public void SetExperience(short experience)
    { this.experience = experience; }
}
