public class Doctor extends Person{
    private String specialization;
    private short experience;
    // Конструктор
    public Doctor(String name, short age, String department, String specialization, short experience)
    {
        super(name, age, department);
        this.specialization = specialization;
        this.experience = experience;
    }
    @Override
    public void PrintInfo()
    {
        System.out.println("Доктор | Имя: " + GetName() + " | Возраст: " + GetAge() + " | Отделение: " + GetDepartment() + " | Специализация: " + specialization + " | Опыт: " + experience);
    }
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
