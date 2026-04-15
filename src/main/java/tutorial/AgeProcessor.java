package tutorial;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AgeProcessor {
    public String processEmployeeData(String input) {
        // Разбиваем строку на отдельных сотрудников
        String[] employees = input.split(";");

        List<Integer> ages = new ArrayList<>();

        // Парсим данные о возрасте каждого сотрудника
        for (String employee : employees) {
            if (!employee.trim().isEmpty()) {
                String[] parts = employee.split(",");
                if (parts.length >= 2) {
                    try {
                        int age = Integer.parseInt(parts[1].trim());
                        ages.add(age);
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
        }
        // Проверяем, что список возрастов не пуст
        if (ages.isEmpty()) {
            return ""; // Возвращаем пустую строку, если нет данных
        }

        // Находим минимальный и максимальный возраст
        int minAge = Collections.min(ages);
        int maxAge = Collections.max(ages);

        // Сортируем список возрастов для нахождения медианы
        Collections.sort(ages);

        double medianAge;
        int size = ages.size();

        // Вычисляем медиану
        if (size % 2 == 0) {
            // Четное количество сотрудников
            medianAge = ((double) ages.get(size / 2 - 1) + ages.get(size / 2)) / 2;
        } else {
            // Нечетное количество сотрудников
            medianAge = ages.get(size / 2);
        }

        // Округляем медиану до целого числа
        int roundedMedianAge = (int) Math.round(medianAge);

        // Формируем итоговую строку
        return minAge + " " + roundedMedianAge + " " + maxAge;
    }
}
