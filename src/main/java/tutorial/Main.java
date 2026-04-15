package tutorial;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AgeProcessor processor = new AgeProcessor();

        // Пример 1
        String input1 = "Иван,28,Инженер;Олег,34,HR;Денис,45,Маркетинг;Анна,30,Инженер;Борис,24,IT";
        System.out.println(processor.processEmployeeData(input1));  // Output: 24 30 45

        // Пример 2
        String input2 = "Павел,28,Инженер;Елена,34,Маркетинг";
        System.out.println(processor.processEmployeeData(input2));  // Output: 28 31 34
    }
}