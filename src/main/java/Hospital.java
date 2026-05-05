import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Hospital {
    private List<Person> people = new ArrayList<>();
    private final String FILE_NAME = "/Users/torirotta/Documents/2 курс/4 семестр/Java Projects/Hospital.dat";
    //private final String LOG_FILE = "/Users/torirotta/Documents/2 курс/4 семестр/Java Projects/hospital_log.txt";
    // Журнал операций, хранится в LinkedList
    private LinkedList<String> operationLog = new LinkedList<>();
    private static final Logger logger = LogManager.getLogger(Hospital.class);
    private void log(String action) {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String logEntry = timestamp + " - " + action;
        // Сохранение в коллекцию LinkedList
        operationLog.add(logEntry);
        // Запись в файл
        logger.info(action);
        // Последние 100 действий, чтобы не нагружать память
        if (operationLog.size() > 100) {
            operationLog.removeFirst();
        }
    }

    // Журнал операций
    //private void log(String action) {
    //    try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
    //        fw.write(new Date() + " - " + action + "\n");
    //    } catch (IOException e) {
    //        System.out.println("Ошибка записи в журнал.");
    //    }
    //}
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
        log("Вывод всех людей на экран.");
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
    {
        log("Добавление человека " + person.GetName());
        people.add(person);
        logger.info("Добавлен новый объект: {} - {}", person.getClass().getSimpleName(), person.GetName());
    }
    // Удалить
    public void DeletePerson(int index)
    {
        if(index >= 0 && index < people.size())
        {
            log("Удаление человека " + people.get(index).GetName());
            logger.info("Из списка удалён объект: {} - {}", people.get(index).getClass().getSimpleName(), people.get(index).GetName());
            people.remove(index);
        }
        else logger.warn("Введён неверный индекс для удаления объекта!");
    }
    // Редактирование (вставляет новый, измененный объект, вместо того, что по индексу)
    public void EditPerson(int index, Person person)
    {
        if(index >= 0 && index < people.size())
        {
            logger.info("Объект с индексом {} отредактирован!", index);
            people.set(index, person);
        } else logger.warn("Введён неверный индекс для редактирования объекта!");
    }
    // Поиск по имени
    public Person SearchByName(String name)
    {
        boolean found = false;
        for(Person person : people)
        {
            if(person.GetName().equals(name))
            {
                logger.info("Объект с именем {} найден!", name);
                found = true;
                return person;
            }
        }
        if(!found)
            logger.warn("Человек с именем {} не найден!", name);
        return null;
    }
    // Фильтрация по типу объекта
    public void FilterByRole(String role)
    {
        logger.info("Запущен фильтр по типу: {}", role);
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
        if(!found) logger.warn("Людей с ролью {} нет!", role);
    }
    // Фильтр по возрасту (старый)
    //public void FilterByAge(short minAge, short maxAge)
    //{
    //    logger.info("Запущен фильтр по возрастам: {} – {}", minAge, maxAge);
    //    if(maxAge<minAge || minAge < 0 || maxAge < 0) { logger.warn("Некорректные значения возрастов!"); return; }
    //    boolean found = false;
    //    for(Person person : people)
    //    {
    //        if(person.GetAge() >= minAge && person.GetAge() <= maxAge)
    //        {
    //            person.PrintInfo();
    //            found = true;
    //        }
    //    }
    //    if(!found) logger.warn("Люди с таким возрастом не найдены!");
    //}
    // Фильтр по возрасту через StreamAPI
    public void FilterByAge(short minAge, short maxAge) {
        logger.info("Запущен StreamAPI фильтр по возрастам: {} – {}", minAge, maxAge);
        List<Person> foundPeople = people.stream()
                .filter(p -> p.GetAge() >= minAge && p.GetAge() <= maxAge)
                .toList();
        if (foundPeople.isEmpty()) {logger.warn("Люди с таким возрастом не найдены!"); }
        else { foundPeople.forEach(Person::PrintInfo); }
    }

    // Фильтр по отделению
    public void FilterByDepartment(String department)
    {
        logger.info("Запущен фильтр по отделению: {}", department);
        boolean found = false;
        for(Person person : people)
        {
            if(person instanceof MedicalPerson)
            {
                if(((MedicalPerson)person).GetDepartment().equals(department)) {
                    person.PrintInfo();
                    found = true;
                }
            }
        }
        if(!found) logger.warn("Медработники с таким отделением не найдены!");
    }
    // Фильтр по диагнозу
    public void FilterByIllness(String illness) {
        logger.info("Запущен фильтр по диагнозу: {}", illness);
        boolean found = false;
        for (Person person : people) {
            if (person instanceof Patient) {
                if (((Patient) person).GetIllness().equalsIgnoreCase(illness)) {
                    person.PrintInfo();
                    found = true;
                }
            }
        }
        if (!found) logger.warn("Пациентов с таким диагнозом не найдено.");
    }

    // Комбинированный фильтр по роли, возрасту, отделению
    public void MixedFilter(String role, String department, short minAge, short maxAge)
    {
        logger.info("Начат комбинированный фильтр по роли - {}, отделению - {}, возрастам {}-{}", role, department, minAge, maxAge);
        boolean found = false;
        if(role.equalsIgnoreCase("Пациент")){
            System.out.println("У объектов роли Пациент отсутствует отделение! Пожалуйста, введите другую роль.");
            return;
        }
        for(Person person : people)
        {
            if(role.equalsIgnoreCase("Доктор") && person instanceof Doctor){
                if(((Doctor) person).GetDepartment().equalsIgnoreCase(department) && person.GetAge() >= minAge && person.GetAge() <= maxAge)
                {
                    person.PrintInfo();
                    found = true;
                }
            }
            else if(role.equalsIgnoreCase("Медработник") && person instanceof Nurse)
            {
                if(((Nurse) person).GetDepartment().equalsIgnoreCase(department) && person.GetAge() >= minAge && person.GetAge()<=maxAge)
                {
                    person.PrintInfo();
                    found = true;
                }
            }
        }
        if(!found) logger.warn("Фильтр не нашел людей с такими параметрами!");
    }

    // Сортировка по имени
    public void SortByName()
    {
        people.sort(Comparator.comparing(Person::GetName));
        logger.info("Список отсортирован по имени!");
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
    // Статистика по отделениям
    public void DepartmentStats() {
        // Список всех уникальных названий отделений
        List<String> departments = new ArrayList<>();
        for (Person person : people) {
            if (person instanceof MedicalPerson) {
                String dep = ((MedicalPerson) person).GetDepartment();
                if (!departments.contains(dep)) {
                    departments.add(dep);
                }
            }
        }
        System.out.println("Статистика по отделениям:");
        for (String deptName : departments) {
            int count = 0;
            for (Person p : people) {
                if (p instanceof MedicalPerson && ((MedicalPerson) p).GetDepartment().equals(deptName))
                    count++;
            }
            System.out.print(deptName + ": ");
            System.out.print(count);
            System.out.println(" человек.");
        }
    }

    // Сохранение данных в файл
    public void SaveToFile()
    {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME)))
        {
            oos.writeObject(people);
            logger.info("Данные сохранены!");
        } catch(IOException e)
        { logger.error("Ошибка записи в файл!" + e.getMessage()); }
    }
    // Загрузка из файла
    public void LoadFromFile()
    {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME)))
        {
            people = (List<Person>) ois.readObject();
            logger.info("Данные из файла загружены!");
        } catch (Exception e)
        { logger.error("Ошибка чтения файла!" + e.getMessage()); }
    }
    // Выплатить зарплаты
    public void PaySalary()
    {
        for(Person person : people)
        {
            if(person instanceof Payable)
            {
                ((Payable) person).PaySalary();
            }
        }
    }
    // Учет зарплат
    public void ShowTotalSalaryExpenses() {
        double total = 0, totalNurses = 0, totalDocs = 0;
        for (Person person : people) {
            if (person instanceof Payable) {
                total += ((Payable) person).CalculateSalary();
                if(person instanceof Doctor) totalDocs += ((Payable) person).CalculateSalary();
                else totalNurses += ((Payable) person).CalculateSalary();
            }
        }
        System.out.println("Общие расходы на зарплаты: " + total + " руб.");
        System.out.println("Расходы на зарплаты докторам: " + totalDocs + " руб.");
        System.out.println("Расходы на зарплаты медработникам: " + totalNurses + " руб.");
    }
    // Статистика крутая
    public void ShowAdvancedStats() {
        // Подсчет количества по ролям
        Map<String, Long> stats = people.stream()
                .collect(Collectors.groupingBy(p -> p.getClass().getSimpleName(), Collectors.counting()));
        System.out.println("Статистика по ролям: " + stats);

        // Средний возраст через DoubleSummaryStatistics
        DoubleSummaryStatistics ageStats = people.stream()
                .collect(Collectors.summarizingDouble(Person::GetAge));
        System.out.println("Средний возраст: " + ageStats.getAverage());

        // 3. Топ-3 самых старых
        System.out.println("Топ-3 долгожителя больницы ---");
        people.stream()
                .sorted(Comparator.comparingInt(Person::GetAge).reversed())
                .limit(3)
                .forEach(p -> System.out.println(p.GetName() + " (" + p.GetAge() + " лет)"));
    }

    // Учёт диагнозов
    public void ShowTotalOfIllness() {
        // Список всех уникальных диагнозов
        List<String> allIllnesses = new ArrayList<>();
        for(Person person : people)
        {
            if(person instanceof Patient){
                String illness = ((Patient) person).GetIllness();
                if(!allIllnesses.contains(illness))
                    allIllnesses.add(illness);
            }
        }
        System.out.println("Статистика по диагнозам:");
        for(int i = 0; i < allIllnesses.size(); i++) {
            int count = 0;
            for (Person person : people) {
                if(person instanceof Patient){
                    if(((Patient) person).GetIllness().equals(allIllnesses.get(i))){
                        count++;
                    }
                }
            }
            System.out.print("Людей с диагнозом " + allIllnesses.get(i) + ": ");
            System.out.println(count);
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
