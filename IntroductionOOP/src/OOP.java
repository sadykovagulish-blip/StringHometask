
// Класс 2: Учебный курс (4 метода, один атрибут private)
class Course {
    public String name;
    public String teacher;
    private Student student; // Сделали этот атрибут приватным!

    // 1. Конструктор
    public Course(String name, String teacher) {
        this.name = name;
        this.teacher = teacher;
    }

    // 2. Записать студента на курс (работает как сеттер для private Student)
    public void enrollStudent(Student s) {
        this.student = s;
        System.out.println(s.name_s + " записан на курс " + this.name);
    }

    // 3. Похвалить студента и дать бонус
    public void giveBonus(double bonus) {
        System.out.println("Преподаватель " + this.teacher + " начислил бонус студенту " + this.student.name_s);
        this.student.addBonus(bonus);
    }

    // 4. Вывод информации о курсе и студенте
    public void displayCourseInfo() {
        System.out.println("Курс: " + this.name + " (Преподаватель: " + this.teacher + ")");
        this.student.display_student_info();
    }
}

public class OOP {
    public static void main(String[] args) {
        Student student1 = new Student("S101", "Alice", 3.5);
        Course javaCourse = new Course("Java OOP", "Mr. Smith");

        // Записываем студента через публичный метод
        javaCourse.enrollStudent(student1);
        javaCourse.displayCourseInfo();

        // Напрямую в main поменять студента нельзя:
        // javaCourse.student = student1; // Выдаст ошибку компиляции (private access)

        // Начисляем бонус через курс
        javaCourse.giveBonus(0.3);
        javaCourse.displayCourseInfo();
    }
}

