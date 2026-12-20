import java.util.*;
import java.util.stream.*;

public class StreamMain {
    public static void main(String[] args) {

        List<Integer> intList = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);

        Stream<Integer> stream = intList.stream();

        stream.filter(x -> x > 0)                    // только положительные
                .filter(x -> x % 2 == 0)               // из них чётные
                .sorted(Comparator.naturalOrder())     // по возрастанию
                .forEach(System.out::println);         // вывести на экран
    }
}
