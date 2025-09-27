package jep502;

public class App {

    static void main(String[] args) {
        StableValue<String> greeting = StableValue.of();

        String message = greeting.orElseSet(() -> "Data from StableValue!");
        System.out.println(message);

        //Utiles para valores inmutables
        //Es útil cuando necesitas un valor que se calcula una sola vez
        // y luego permanece constante, incluso si varios hilos acceden a él al mismo tiempo.
        //evitas el synchronized
    }
}
