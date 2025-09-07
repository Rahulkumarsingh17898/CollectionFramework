package com.rkstech.collection;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CollectionBasicL1 {

    static class Person {
        @Override
        public String toString() {
            return "Person{" +
                    "name='" + name + '\'' +
                    ", age=" + age +
                    '}';
        }

        private String name;
        private int age;
        public Person(String name, int age) {
            this.name = name; this.age = age;
        }
        public String getName() { return name; }
        public int getAge() { return age; }
    }

    public static void main(String[] args) {
        List<String> randomNames = Arrays.asList("123 456","234 567","345 678");

        // ===== FlatMap Example =====
        System.out.println("\n=== FlatMap Example ===");
        randomNames.stream().map(x -> x.split(" ")).flatMap(list -> List.of(list).stream()).forEach(System.out::println);

        Function<String[], Stream<String>> customFun = x -> Arrays.stream(x);
        System.out.println("\n=== FlatMap with Custom Function ===");
        randomNames.stream().map(x -> x.split(" ")).flatMap(customFun).forEach(System.out::println);

        List<String> names = Arrays.asList("alice", "bob", "charlie", "ann");

        // ===== Task 1: Uppercase All Strings =====
        System.out.println("\n=== Task 1: Uppercase All Strings ===");
        names.stream().map(String::toUpperCase).forEach(System.out::println);

        // ===== Task 2: Filter Names Starting with 'A' =====
        System.out.println("\n=== Task 2: Filter Names Starting with 'A' ===");
        names.stream().map(String::toUpperCase).filter(x -> x.startsWith("A")).forEach(System.out::println);

        // ===== Task 3: Split Sentences into Words =====
        System.out.println("\n=== Task 3: Split Sentences into Words ===");
        List<String> sentences = Arrays.asList("hello world", "java streams", "flat map");
        sentences.stream().map(x -> x.split(" ")).flatMap(Arrays::stream).forEach(System.out::println);

        // ===== Task 4: Sort Names by Length =====
        System.out.println("\n=== Task 4: Sort Names by Length ===");
        names.stream().sorted((x1, x2) -> x1.length() - x2.length()).forEach(System.out::println);

        System.out.println("\n=== Task 4: Lexicographical Sort ===");
        names.stream().sorted(String::compareTo).forEach(System.out::println);

        System.out.println("\n=== Task 4: Length Sort using Integer.compare ===");
        names.stream().sorted((x1, x2) -> Integer.compare(x1.length(), x2.length())).forEach(System.out::println);

        System.out.println("\n=== Task 4: Using Comparator.comparingInt ===");
        names.stream().sorted(Comparator.comparingInt(String::length)).forEach(System.out::println);

        System.out.println("\n=== Task 4: Chained Comparator ===");
        names.stream().sorted(
                Comparator.comparingInt(String::length).thenComparing(String::compareTo)
        ).forEach(System.out::println);

        // ===== Task 5: Remove Duplicates and Sort Alphabetically =====
        System.out.println("\n=== Task 5: Remove Duplicates and Sort Alphabetically ===");
        List<String> fruits = Arrays.asList("apple", "banana", "apple", "orange", "banana");
        fruits.stream().distinct().sorted().forEach(System.out::println);

        // ===== Task 6: Extract Names from People =====
        System.out.println("\n=== Task 6: Extract Names from People ===");
        List<Person> people = Arrays.asList(
                new Person("Alice", 30),
                new Person("Bob", 25),
                new Person("Charlie", 35),
                new Person("David", 28),
                new Person("Eva", 30)
        );
        List<String> peopleNames = people.stream().map(Person::getName).toList();
        peopleNames.forEach(System.out::println);

        // ===== Task 7: Filter People Older Than 30 =====
        System.out.println("\n=== Task 7: People Older Than 30 ===");
        List<Person> olderAged = people.stream().filter(x -> x.getAge() > 30).toList();
        olderAged.stream().map(Person::getName).forEach(System.out::println);

        // ===== Task 8: Find the Oldest Person =====
        System.out.println("\n=== Task 8: Find the Oldest Person ===");
        Optional<Person> oldestGuy = people.stream().max((x, y) -> Integer.compare(x.getAge(), y.getAge()));
        Optional<Person> oldestGuy2 = people.stream().max(Comparator.comparingInt(Person::getAge));
        oldestGuy.ifPresent(p -> System.out.println("Oldest (manual): " + p.getName()));
        System.out.println("Oldest (comparingInt): " + oldestGuy2.get().getName());

        // ===== Explanation of Function + compareTo =====
        Function<Person, Integer> keyExtractor = Person::getAge;
        keyExtractor.apply(new Person("", 5)).compareTo(keyExtractor.apply(new Person("", 5)));

        // ===== Task 9: Group People by Age =====
        System.out.println("\n=== Task 9: Group People by Age ===");
        Map<Integer, List<Person>> map = people.stream().collect(Collectors.groupingBy(Person::getAge));
        map.forEach((age, persons) -> {
            System.out.println(age + ": " + persons.stream().map(Person::getName).collect(Collectors.joining(", ")));
        });

        // ===== Task 10: Count People per Age =====
        System.out.println("\n=== Task 10: Count People per Age ===");
        Map<Integer, Long> map2 = people.stream().collect(Collectors.groupingBy(Person::getAge, Collectors.counting()));
        map2.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}
