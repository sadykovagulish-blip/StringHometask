class Student{
    public String student_id;
    public String name_s;
    private double gpa_s;

public Student (String student_id,String studentName,double studentGpa){
    this.student_id=student_id;
    this.name_s=studentName;
    this.gpa_s=studentGpa;}

    public double getGpa_s() {
        return this.gpa_s;}


    public void set_gpa(double new_gpa) {
        if (new_gpa >= 0.0 && new_gpa <= 4.0) {
            this.gpa_s = new_gpa;
        } else {
            System.out.println("Input error: GPA must be between 0.0 and 4.0");
        }
    }

    public void addBonus(double bonus) {
        set_gpa(this.gpa_s + bonus);
    }

    public void display_student_info() {
        System.out.println("ID: " + this.student_id + " | Name: " + this.name_s + " | GPA: " + this.gpa_s);
    }



}
public class Main {
    public static void main(String[] args) {
// Создаем двух студентов (Задача 2)
        Student student1 = new Student("S101", "Alice", 3.8);
        Student student2 = new Student("S102", "Bob", 2.9);

        student1.display_student_info();
        student2.display_student_info();

// Проверка инкапсуляции (Задача 3):
// student1.gpa_s = 5.5; // Выдаст ошибку компиляции (private access)

        student1.set_gpa(5.5); // Сработает защита ("Input error"), оценка останется 3.8
        student1.display_student_info();}}













