package Student;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

// Класс для управления студентами
class StudentManagement {
    // Метод для удаления студентов со средним баллом < 3
    public static void removeUnderperformingStudents(Set<Student> students) {
        // Использование итератора для безопасного удаления элементов во время обхода
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            // Если средний балл меньше 3, удаление студента из коллекции
            if (student.getAverageGrade() < 3.0) {
                iterator.remove();
                System.out.println("Удален студент: " + student.getName());
            }
        }
    }

    // Метод для перевода студентов на следующий курс (если средний балл >= 3)
    public static void promoteStudents(Set<Student> students) {
        for (Student student : students) {
            // Если средний балл >= 3, увеличение курса на 1
            if (student.getAverageGrade() >= 3.0) {
                student.setCourse(student.getCourse() + 1);
                System.out.println("Студент " + student.getName() + " переведен на курс " + student.getCourse());
            }
        }
    }

    // Метод для печати студентов определенного курса
    public static void printStudents(Set<Student> students, int course) {
        System.out.println("Студенты " + course + " курса:");
        boolean found = false;
        // Проход по всем студентам и вывод тех, кто учится на указанном курсе
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println("- " + student.getName() + " (группа: " + student.getGroup() + ")");
                found = true;
            }
        }
        if (!found) {
            System.out.println("На курсе " + course + " нет студентов.");
        }
    }

    // Демонстрация работы программы
    public static void main(String[] args) {
        // Создание коллекции студентов
        Set<Student> students = new HashSet<>();

        // Добавление студентов с разными оценками
        students.add(new Student("Иван Иванов", "ГР-1", 1, Arrays.asList(4, 5, 3, 4)));
        students.add(new Student("Петр Петров", "ГР-1", 1, Arrays.asList(2, 3, 2, 2)));
        students.add(new Student("Мария Сидорова", "ГР-2", 2, Arrays.asList(5, 5, 4, 5)));
        students.add(new Student("Анна Козлова", "ГР-2", 2, Arrays.asList(3, 3, 2, 3)));

        System.out.println("Исходный список студентов:");
        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("\n--- Удаление студентов с средним баллом < 3 ---");
        removeUnderperformingStudents(students);

        System.out.println("\nСписок после удаления:");
        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("\n--- Перевод студентов на следующий курс ---");
        promoteStudents(students);

        System.out.println("\nФинальный список студентов:");
        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("\n--- Печать студентов по курсу ---");
        printStudents(students, 2);
        printStudents(students, 3);
    }
}
