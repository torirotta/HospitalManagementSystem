public class Patient extends Person{
    private String illness;
    private Doctor assignedDoctor;
    // Конструктор
    public Patient(String name, short age, String department, String illness, Doctor assignedDoctor)
    {
        super(name, age, department);
        this.illness = illness;
        this.assignedDoctor = assignedDoctor;
    }
    @Override
    public void PrintInfo()
    {
        System.out.println("Пациент | Имя: " + GetName() + " | Возраст: " + GetAge() + " | Отделение: " + GetDepartment() + " | Диагноз: " + illness + " | Доктор: " + assignedDoctor.GetName());
    }
    // Геттеры
    public String GetIllness()
    { return illness; }
    public Doctor GetAssignedDoctor()
    { return assignedDoctor; }
    // Сеттеры
    public void SetIllness(String illness)
    { this.illness = illness; }
    public void SetAssignedDoctor(Doctor assignedDoctor)
    { this.assignedDoctor = assignedDoctor; }
}
