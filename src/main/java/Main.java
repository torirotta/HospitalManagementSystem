import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        Hospital hospital = new Hospital();
        hospital.LoadFromFile(); // Загружаем всех людей из файла
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        final String password = "meow";

        while (running)
        {
            hospital.PrintMenu();
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice)
            {
                case 1: // Добавление доктора
                {
                    System.out.println("Введите имя доктора:");
                    String name = sc.nextLine();
                    System.out.println("Введите возраст доктора:");
                    short age = sc.nextShort();
                    sc.nextLine();
                    System.out.println("Введите отделение доктора:");
                    String department = sc.nextLine();
                    System.out.println("Введите специализацию доктора:");
                    String specialization = sc.nextLine();
                    System.out.println("Введите опыт доктора:");
                    short experience = sc.nextShort();
                    sc.nextLine();
                    System.out.println("Введите зарплату доктора:");
                    int salary = sc.nextInt();
                    sc.nextLine();
                    hospital.AddPerson(new Doctor(name, age, department, salary, specialization, experience));
                    System.out.println("Доктор добавлен!");
                    break;
                }
                case 2: // Добавление медработника
                {
                    System.out.println("Введите имя медработника:");
                    String name = sc.nextLine();
                    System.out.println("Введите возраст медработника:");
                    short age = sc.nextShort();
                    sc.nextLine();
                    System.out.println("Введите отделение медработника:");
                    String department = sc.nextLine();
                    System.out.println("Выберите смену медработника (1 - дневная, 0 - ночная):");
                    short choiceOfShift = -1;
                    while(choiceOfShift != 0 && choiceOfShift != 1) {
                        choiceOfShift = sc.nextShort();
                        sc.nextLine();
                    }
                    boolean shift;
                    if(choiceOfShift == 1)
                        shift = true;
                    else shift = false;
                    System.out.println("Введите зарплату медработника:");
                    int salary = sc.nextInt();
                    sc.nextLine();
                    hospital.AddPerson(new Nurse(name, age, department, salary, shift));
                    System.out.println("Медработник добавлен!");
                    break;
                }
                case 3: // Добавление пациента
                {
                    ArrayList<Doctor> docs = hospital.ReturnDocs(); // Все доктора
                    System.out.println("Введите имя пациента:");
                    String name = sc.nextLine();
                    System.out.println("Введите возраст пациента:");
                    short age = sc.nextShort();
                    sc.nextLine();
                    System.out.println("Введите диагноз пациента:");
                    String illness = sc.nextLine();
                    // Выбор доктора, приписанного пациенту
                    int i = 1;
                    for(Doctor doc : docs)
                    {
                        System.out.print(i++);
                        System.out.print('\t');
                        doc.PrintInfo();
                    }
                    System.out.println("Выберите доктора, приписанного пациенту:");
                    int choiceOfDoc = sc.nextInt();
                    sc.nextLine();
                    hospital.AddPerson(new Patient(name, age, illness, docs.get(choiceOfDoc-1)));
                    System.out.println("Пациент добавлен!");
                    break;
                }
                case 4: // Вывести всех людей
                {
                    hospital.PrintAll();
                    break;
                }
                case 5: // Удаление человека (админ)
                {
                    System.out.println("Введите пароль администратора: ");
                    String userPassword = sc.nextLine();
                    if(userPassword.equals(password))
                    {
                        hospital.PrintAll();
                        System.out.println("Введите индекс человека, которого Вы хотите удалить: ");
                        int index = sc.nextInt();
                        sc.nextLine();
                        hospital.DeletePerson(index);
                        System.out.println("Человек удалён!");
                    } else {
                        System.out.println("Неверный пароль!");
                    }
                    break;
                }
                case 6: // Редактировать диагноз пациента
                {
                    while(true)
                    {
                        System.out.println("Выберите пациента, диагноз которого вы хотите отредактировать: ");
                        hospital.PrintAll();
                        int choiceOfPatient = sc.nextInt();
                        sc.nextLine();
                        if(!(hospital.GetAllPeople().get(choiceOfPatient) instanceof Patient))
                        {
                            System.out.println("Вы выбрали не пациента! Пожалуйста, выберите пациента.");
                            continue;
                        }
                        Patient newPatient = (Patient) hospital.GetAllPeople().get(choiceOfPatient);
                        System.out.println("Введите новый диагноз:");
                        String newIllness = sc.nextLine();
                        newPatient.SetIllness(newIllness);
                        hospital.EditPerson(choiceOfPatient, newPatient);
                        break;
                    }
                    break;
                }
                case 7: // Редактировать специализацию доктора
                {
                    while(true)
                    {
                        System.out.println("Выберите доктора, специализацию которого вы хотите отредактировать: ");
                        hospital.PrintAll();
                        int choiceOfDoc = sc.nextInt();
                        sc.nextLine();
                        if(!(hospital.GetAllPeople().get(choiceOfDoc) instanceof Doctor))
                        {
                            System.out.println("Вы выбрали не доктора! Пожалуйста, выберите доктора.");
                            continue;
                        }
                        Doctor newDoctor = (Doctor) hospital.GetAllPeople().get(choiceOfDoc);
                        System.out.println("Введите новую специализацию:");
                        String newSpec = sc.nextLine();
                        newDoctor.SetSpecialization(newSpec);
                        hospital.EditPerson(choiceOfDoc, newDoctor);
                        break;
                    }
                    break;
                }
                case 8: // Поиск человека по имени
                {
                    System.out.println("Введите имя:");
                    String name = sc.nextLine();
                    Person foundPerson = hospital.SearchByName(name);
                    if(foundPerson != null)
                        foundPerson.PrintInfo();
                    break;
                }
                case 9: // Фильтр по роли
                {
                    System.out.println("Введите роль:");
                    String role = sc.nextLine();
                    hospital.FilterByRole(role);
                    break;
                }
                case 10: // Фильтр по возрасту
                {
                    System.out.println("Введите минимальный возраст:");
                    short minAge = sc.nextShort();
                    sc.nextLine();
                    System.out.println("Введите максимальный возраст:");
                    short maxAge = sc.nextShort();
                    sc.nextLine();
                    hospital.FilterByAge(minAge, maxAge);
                    break;
                }
                case 11: // Фильтр по отделению
                {
                    System.out.println("Введите отделение:");
                    String department = sc.nextLine();
                    hospital.FilterByDepartment(department);
                    break;
                }
                case 12: // Сортировка по имени
                {
                    hospital.SortByName();
                    break;
                }
                case 13: // Сортировка по отделению
                {
                    //hospital.SortByDepartment();
                    break;
                }
                case 14: // Статистика по ролям
                {
                    hospital.ShowStatistics();
                    break;
                }
                case 15: // Сохранить данные в файл
                {
                    hospital.SaveToFile();
                    break;
                }
                case 16: {
                    running = false;
                    break;
                }
            }
        }
    }
}
