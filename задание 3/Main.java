import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Integer> intList = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);

        // Шаг 1: оставляем только положительные
        List<Integer> positives = new ArrayList<>();
        for (int x : intList) {
            if (x > 0) {
                positives.add(x);
            }
        }

        // Шаг 2: из них оставляем чётные
        List<Integer> evenPositives = new ArrayList<>();
        for (int x : positives) {
            if (x % 2 == 0) {
                evenPositives.add(x);
            }
        }

        // Шаг 3: сортируем по возрастанию
        Collections.sort(evenPositives);

        // Шаг 4: выводим на экран
        for (int x : evenPositives) {
            System.out.println(x);
        }
    }
}

