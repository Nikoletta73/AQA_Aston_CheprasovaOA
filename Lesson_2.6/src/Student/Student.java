package Student;

import java.util.ArrayList;
import java.util.List;

// Класс Student для представления студента
class Student {
    // Поля класса: имя, группа, курс и список оценок
    private final String name;
    private final String group;
    private int course;
    private final List<Integer> grades;

    // Конструктор класса для инициализации полей
    public Student(String name, String group, int course, List<Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = new ArrayList<>(grades); // Создаем копию списка для безопасности
    }

    // Геттеры и сеттеры для доступа к полям
    public String getName() {
        return name;
    }

    public String getGroup() { // ДОБАВЛЕН отсутствующий геттер для group
        return group;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    // Метод для вычисления среднего балла
    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.size();
    }

    // Переопределение метода toString для удобного вывода информации о студенте
    @Override
    public String toString() {
        return "Student{name='" + name + "', group='" + group +
                "', course=" + course + ", grades=" + grades +
                ", avg=" + String.format("%.2f", getAverageGrade()) + "}";
    }
}

