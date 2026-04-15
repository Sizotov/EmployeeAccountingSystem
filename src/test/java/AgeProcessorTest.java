import org.junit.Test;
import tutorial.AgeProcessor;

import static org.junit.Assert.assertEquals;

public class AgeProcessorTest {
    private final AgeProcessor processor = new AgeProcessor();

    @Test
    public void testNormalCaseEvenEmployees() {
        // Четное количество сотрудников
        String input = "Иван,28,Инженер;Олег,34,HR;Денис,45,Маркетинг;Анна,30,Инженер";
        assertEquals("28 32 45", processor.processEmployeeData(input));
    }

    @Test
    public void testNormalCaseOddEmployees() {
        // Нечетное количество сотрудников
        String input = "Иван,28,Инженер;Олег,34,HR;Денис,45,Маркетинг;Анна,30,Инженер;Борис,24,IT";
        assertEquals("24 30 45", processor.processEmployeeData(input));
    }

    @Test
    public void testSingleEmployee() {
        // Один сотрудник
        String input = "Иван,28,Инженер";
        assertEquals("28 28 28", processor.processEmployeeData(input));
    }

    @Test
    public void testTwoEmployees() {
        // Два сотрудника
        String input = "Иван,28,Инженер;Олег,34,HR";
        assertEquals("28 31 34", processor.processEmployeeData(input));
    }

    @Test
    public void testAllSameAge() {
        // Все сотрудники одного возраста
        String input = "Иван,28,Инженер;Олег,28,HR;Денис,28,Маркетинг";
        assertEquals("28 28 28", processor.processEmployeeData(input));
    }

    @Test
    public void testInvalidInput() {
        // Некорректные данные
        String input = "Иван,abc,Инженер;Олег,34,HR";
        assertEquals("34 34 34", processor.processEmployeeData(input));
    }

    @Test
    public void testNoData() {
        // Нет данных
        String input = "";
        assertEquals("", processor.processEmployeeData(input));
    }

    @Test
    public void testLargeDataset() {
        // Много сотрудников (до 100)
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 100; i++) {
            sb.append("Сотрудник").append(i).append(",").append(i * 2).append(",Отдел");
            if (i != 100) {
                sb.append(";");
            }
        }
        String input = sb.toString();
        assertEquals("2 101 200", processor.processEmployeeData(input));
    }
}
