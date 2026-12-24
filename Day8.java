
    
import java.util.*;


public class Day8 {

    // 6. RECORDS
    record Student(String name, int age) {}

    // 8. SEALED CLASSES
    sealed interface Shape permits Circle, Rectangle {}

    record Circle(double radius) implements Shape {}

    record Rectangle(double length, double width)
            implements Shape {}

    public static void main(String[] args) throws Exception {

        // 1. VAR - Type Inference
        System.out.println("1. VAR");

        var name = "Sai";
        var age = 21;

        System.out.println(name);
        System.out.println(age);


        // 2. STRING METHODS
        System.out.println("\n2. STRING METHODS");

        String str = "  Hello Java  ";

        System.out.println(str.isBlank());
        System.out.println(str.strip());
        System.out.println("Java ".repeat(3));


        // 3. STREAM API
        System.out.println("\n3. STREAM API");

        List<Integer> numbers =
                List.of(10, 15, 20, 25, 30);

        List<Integer> result = numbers.stream()
                .filter(n -> n > 15)
                .map(n -> n * 2)
                .toList();

        System.out.println(result);


        // 4. SWITCH EXPRESSIONS
        System.out.println("\n4. SWITCH EXPRESSIONS");

        int day = 2;

        String dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Invalid day";
        };

        System.out.println(dayName);


        // 5. TEXT BLOCKS
        System.out.println("\n5. TEXT BLOCKS");

        String json = """
                {
                    "name": "Sai",
                    "age": 21,
                    "course": "CSE"
                }
                """;

        System.out.println(json);


        // 6. RECORDS
        System.out.println("6. RECORDS");

        Student s = new Student("Sai", 21);

        System.out.println(s.name());
        System.out.println(s.age());


        // 7. PATTERN MATCHING
        System.out.println("\n7. PATTERN MATCHING");

        Object obj = "Hello Java";

        if (obj instanceof String text) {
            System.out.println(text.length());
        }

        // Pattern matching in switch
        Object value = 100;

        switch (value) {
            case Integer i ->
                    System.out.println("Integer: " + i);

            case String s1 ->
                    System.out.println("String: " + s1);

            default ->
                    System.out.println("Other type");
        }


        // 8. SEALED CLASSES
        System.out.println("\n8. SEALED CLASSES");

        Shape shape = new Circle(5);

        if (shape instanceof Circle c) {
            System.out.println("Radius: " + c.radius());
        }


        // 9. VIRTUAL THREADS
        System.out.println("\n9. VIRTUAL THREADS");

        Thread thread = Thread.startVirtualThread(() -> {
            System.out.println("Running virtual thread");
        });

        thread.join();


        // 10. SEQUENCED COLLECTIONS
        System.out.println("\n10. SEQUENCED COLLECTIONS");

        SequencedCollection<String> names =
                new ArrayList<>();

        names.addFirst("Java");
        names.addLast("Python");
        names.addLast("SQL");

        System.out.println("First: " + names.getFirst());
        System.out.println("Last: " + names.getLast());

        System.out.println("All: " + names);

        System.out.println("Reversed: " + names.reversed());

    }
}
