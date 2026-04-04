import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class Hospital {
    private List<Person> people = new ArrayList();
    private final String FILE_NAME = "/Users/torirotta/Documents/2 курс/4 семестр/Java Projects/Hospital.dat";
    // Меню
    public void PrintMenu()
    {
        System.out.println("МЕНЮ БОЛЬНИЦЫ");
        System.out.println("1. Добавить Доктора");
        System.out.println("2. Добавить Медработника");
        System.out.println("3. Добавить Пациента");
        System.out.println("4. Показать всех людей в больнице");
        System.out.println("5. Удалить человека (админ)");
        System.out.println("6. Редактировать диагноз пациента");
        System.out.println("7. Редактировать специализацию доктора");
        System.out.println("8. Поиск человека по имени");
        System.out.println("9. Фильтр по роли");
        System.out.println("10. Фильтр по возрасту");
        System.out.println("11. Фильтр по отделению");
        System.out.println("12. Сортировка по имени");
        System.out.println("13. Сортировка по отделению");
        System.out.println("14. Статистика по ролям");
        System.out.println("15. Сохранить данные");
        System.out.println("16. Выход");
        System.out.print("Выберите действие: ");
    }
    // Вывести всех людей на экран
    public void PrintAll()
    {
        if(people.isEmpty()) { System.out.println("Список пуст!"); }
        else {
            for(int i = 0; i < people.size(); i++)
            {
                System.out.print(i);
                System.out.print('\t');
                people.get(i).PrintInfo();
            }
        }
    }
    // Добавить
    public void AddPerson(Person person)
    { people.add(person); }
    // Удалить
    public void DeletePerson(int index)
    {
        if(index >= 0 && index < people.size())
        {
            System.out.println("Удален: " + people.get(index).GetName());
            people.remove(index);
        }
        else System.out.println("Некорректный индекс!");
    }
    // Редактирование (вставляет новый, измененный объект вместо того, что по индексу)
    public void EditPerson(int index, Person person)
    { people.set(index, person); }
    // Поиск по имени
    public Person SearchByName(String name)
    {
        boolean found = false;
        for(Person person : people)
        {
            if(person.GetName().equals(name))
            {
                found = true;
                return person;
            }
        }
        if(!found)
            System.out.println("Человек с таким именем не найден!");
        return null;
    }
    // Фильтрация по типу объекта
    public void FilterByRole(String role)
    {
        boolean found = false;
        for(Person person : people)
        {
            if(role.equalsIgnoreCase("Доктор") && person instanceof Doctor) {
                person.PrintInfo();
                found = true;
            }
            else if(role.equalsIgnoreCase("Медработник") && person instanceof Nurse)
            {
                person.PrintInfo();
                found = true;
            }
            else if(role.equalsIgnoreCase("Пациент") && person instanceof Patient)
            {
                person.PrintInfo();
                found = true;
            }
        }
        if(!found) System.out.println("Людей с такой ролью нет!");
    }
    // Фильтр по возрасту
    public void FilterByAge(short minAge, short maxAge)
    {
        boolean found = false;
        for(Person person : people)
        {
            if(person.GetAge() >= minAge && person.GetAge() <= maxAge)
            {
                person.PrintInfo();
                found = true;
            }
        }
        if(!found) System.out.println("Люди с таким возрастом не найдены!");
    }
    // Фильтр по отделению
    public void FilterByDepartment(String department)
    {
        boolean found = false;
        for(Person person : people)
        {
            if(person.GetDepartment().equals(department))
            {
                person.PrintInfo();
                found = true;
            }
        }
        if(!found) System.out.println("Люди с таким отделением не найдены!");
    }
    // Сортировка по имени
    public void SortByName()
    {
        people.sort(Comparator.comparing(Person::GetName));
        System.out.println("Список отсортирован по имени!");
    }
    // Сортировка по отделению
    public void SortByDepartment()
    {
        people.sort(Comparator.comparing(Person::GetDepartment));
        System.out.println("Список отсортирован по отделению!");
    }
    // Статистика по ролям
    public void ShowStatistics()
    {
        int countDocs = 0, countNurses = 0, countPatients = 0;
        for(Person person : people)
        {
            if (person instanceof Doctor) countDocs++;
            else if(person instanceof Nurse) countNurses++;
            else if(person instanceof Patient) countPatients++;
        }
        System.out.println("Статистика по больнице:");
        System.out.println("Количество докторов: " + countDocs);
        System.out.println("Количество медработников: " + countNurses);
        System.out.println("Количество пациентов: " + countPatients);
        System.out.println("Общее количество людей: " + people.size());
    }
    // Сохранение данных в файл
    public void SaveToFile()
    {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME)))
        {
            oos.writeObject(people);
            System.out.println("Данные сохранены!");
        } catch(IOException e)
        {
            System.out.println("Ошибка!" + e.getMessage());
        }
    }
    // Загрузка из файла
    public void LoadFromFile()
    {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME)))
        {
            people = (List<Person>) ois.readObject();
            System.out.println("Данные из файла загружены!");
        } catch (Exception e)
        {
            System.out.println("Ошибка! " + e.getMessage());
        }
    }

    // Утилиты
    // Заполнение массива докторами
    public ArrayList<Doctor> ReturnDocs()
    {
        ArrayList<Doctor> docs = new ArrayList<>();
        for(Person person : people)
        {
            if(person instanceof Doctor)
                docs.add((Doctor) person); // Приведение типов, потому что в people - объекты типа Person
        }
        return docs;
    }
    // Вывод всех пациентов
    public void PrintPatients()
    {
        int i = 0;
        for(Person person : people)
        {
            if(person instanceof Patient) {
                System.out.println(i + '\t');
                person.PrintInfo();
            }
        }
    }
    // Вернуть массив всех людей
    public List<Person> GetAllPeople()
    { return people; }
}
