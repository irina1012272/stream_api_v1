public class Main {
    public static void main(String[] args) {

        // Создаём калькулятор через Supplier
        Calculator calc = Calculator.instance.get();

        int a = calc.plus.apply(1, 2);   // 3
        int b = calc.minus.apply(1, 1);  // 0

        // Обрабатываем ошибку деления на ноль(да , я заметила этот подводный камень )
        try {
            int c = calc.devide.apply(a, b);
            calc.println.accept(c);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: на ноль делить нельзя!");
        }

        // Проверим остальные операции, чтобы всё ожило
        calc.println.accept(calc.multiply.apply(a, 5)); // 15
        calc.println.accept(calc.pow.apply(a));         // 9
        calc.println.accept(calc.abs.apply(-7));        // 7
        System.out.println(calc.isPositive.test(-7));   // false
    }
}
