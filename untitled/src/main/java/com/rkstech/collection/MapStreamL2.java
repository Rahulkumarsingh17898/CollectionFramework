package com.rkstech.collection;
import java.util.*;
import java.util.stream.Collectors;

public class MapStreamL2 {
    // 🧾 Employee model

    static class Employee {
        private String name;
        private String department;
        private double salary;

        public Employee(String name, String department, double salary) {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public double getSalary() {
            return salary;
        }

        @Override
        public String toString() {
            return name + " (" + department + ", $" + salary + ")";
        }
    }

    public static void main(String[] args) {
        // 🧪 Sample data
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "IT", 80000),
                new Employee("Bob", "HR", 65000),
                new Employee("Charlie", "IT", 92000),
                new Employee("David", "Finance", 105000),
                new Employee("Eve", "HR", 68000),
                new Employee("Frank", "IT", 78000),
                new Employee("Grace", "Finance", 98000)
        );

        // Group employees by department
        Map<String, List<Employee>> deptToEmployees = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        // 🔧 Task A: Count of employees in each department
        System.out.println("\\n===== Task A: Count of employees in each department =====");
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()))
                .forEach((k, v) -> System.out.println("Dept: " + k + " | Count: " + v));

        // 🔧 Task B: Flat list of employee names
        System.out.println("\\n===== Task B: Flat list of employee names =====");
        List<String> empNamesFlatt = deptToEmployees.entrySet().stream()
                .flatMap(x -> x.getValue().stream())
                .map(Employee::getName)
                .toList();
        empNamesFlatt.forEach(System.out::println);

        // 🔧 Task C: Top 2 departments by salary expense
        System.out.println("\\n===== Task C: Top 2 departments by salary expense =====");
        Map<String, Double> deptSalaryExpense = new HashMap<>();
        deptSalaryExpense.put("IT", 250000.0);
        deptSalaryExpense.put("HR", 135000.0);
        deptSalaryExpense.put("Finance", 203000.0);

        deptSalaryExpense.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(2)
                .peek(entry -> System.out.println("Dept: " + entry.getKey() + " | Total: " + entry.getValue()))
                .toList();

        // 🔧 Task D: Sort departments by number of employees (descending)
        System.out.println("\\n===== Task D: Sort departments by number of employees (descending) =====");

        System.out.println("\\nApproach 1: Using o2.size() - o1.size()");
        deptToEmployees.entrySet().stream()
                .sorted(Map.Entry.comparingByValue((o1, o2) -> Integer.compare(o2.size(), o1.size())))
                .forEach(entry -> System.out.println("Dept: " + entry.getKey() + " | Size: " + entry.getValue().size()));

        System.out.println("\\nApproach 2: Using comparingInt + reversed()");
        deptToEmployees.entrySet().stream()
                .sorted(Map.Entry.<String, List<Employee>>comparingByValue(
                        Comparator.comparingInt((List<Employee> l) -> l.size()).reversed()))
                .forEach(entry -> System.out.println("Dept: " + entry.getKey() + " | Size: " + entry.getValue().size()));

        System.out.println("\\nApproach 3: Using a Comparator variable");
        Comparator<List<Employee>> cmp = Comparator.comparingInt((List<Employee> l) -> l.size()).reversed();
        deptToEmployees.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(cmp))
                .forEach(entry -> System.out.println("Dept: " + entry.getKey() + " | Size: " + entry.getValue().size()));
    }
}
