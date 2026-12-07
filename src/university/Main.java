import java.text.SimpleDateFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");

        System.out.print("Название университета: ");
        University uni = new University(in.nextLine());

        // структура университета
        Employee dean = new AdministrativeEmployee(1, "Иванов И.И.", "ivanov@uni.ru");
        Faculty faculty = new Faculty("ФКН", dean);
        Institute institute = new Institute("Кафедра информационных систем", "ул. Университетская, 1");
        faculty.addInstitute(institute);
        uni.addFaculty(faculty);

        // научные сотрудники и преподаватель
        Lecturer lecturer = new Lecturer(2, "Петров П.П.", "petrov@uni.ru", "Базы данных");
        ResearchAssociate researcher = new ResearchAssociate(3, "Сидорова А.А.", "sidorova@uni.ru", "Искусственный интеллект");
        lecturer.attachToInstitute(institute);
        researcher.attachToInstitute(institute);

        // курс
        Course course = new Course("Проектирование ИС", 101, 4);
        lecturer.teach(course);

        // проект
        Project project = new Project("Умный кампус",
                df.parse("2024-09-01"), df.parse("2025-06-30"));
        System.out.print("Сколько часов " + researcher.name + " работает над проектом: ");
        int hours = in.nextInt();
        researcher.joinProject(project, hours);

        // вывод
        System.out.println("\n=== " + uni.name + " ===");
        for (Faculty f : uni.faculties) {
            System.out.println("Факультет: " + f.name + ", декан: " + f.dean.name);
            for (Institute i : f.institutes) {
                System.out.println("  Кафедра: " + i.name + ", адрес: " + i.address);
                for (ResearchAssociate a : i.associates) {
                    System.out.println("    Научный сотрудник: " + a.name
                            + " (" + a.email + "), область: " + a.fieldOfStudy);
                }
            }
        }
        for (Lecturer l : course.lecturers) {
            System.out.println("Курс \"" + course.name + "\" (id " + course.id + ", "
                    + course.hours + " ч/нед) ведёт: " + l.name);
        }
        for (Participation p : project.participations) {
            System.out.println("Проект \"" + p.project.name + "\" ("
                    + df.format(p.project.start) + " - " + df.format(p.project.end) + "): "
                    + p.associate.name + ", " + p.hours + " ч");
        }
        System.out.println("Всего сотрудников: " + Employee.counter);
    }
}