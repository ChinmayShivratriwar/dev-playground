package com.chinmayshivratriwar.dev_playground.stream;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Medium {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "John", "IT", 90000, 30),
                new Employee(2, "Alice", "HR", 70000, 25),
                new Employee(3, "Bob", "IT", 80000, 28),
                new Employee(4, "David", "Finance", 95000, 35),
                new Employee(5, "Emma", "HR", 85000, 32),
                new Employee(6, "Mike", "IT", 90000, 29)
        );

        //1, All names of emps earning mroe than 80k
        System.out.println("All names of emps earning more than 80k " + employees.stream()
                .filter(e -> e.getSalary() > 80000)
                .map(e -> e.getName())
                .toList()
        );

        //2 find names of emps grater than 30 and sort alphabetically
        System.out.println("Names of emps greater than 30 and sort alphabetically " + employees.stream()
                .filter(e -> e.getAge() > 30)
                .map(e -> e.getName())
                .sorted()
                .toList()
        );

        //3 convert emps name to uppercase where sal > 90k
        System.out.println("Convert emps name to uppercase where sal > 90k " + employees.stream()
                .filter(e -> e.getSalary() > 90000)
                .map(e -> e.getName().toUpperCase())
                .toList()
        );

        //4 find sqyare of all even numbers in a list
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("Square of all even numbers in a list " + numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .toList()
        );

        //5 Top 3 most paid employees
        System.out.println("Top 3 most paid employees " + employees.stream()
                .sorted(Comparator.comparing((Employee e) -> e.getSalary())
                        .thenComparing(Employee::getAge)
                        .reversed()
                ).limit(3)
                .toList());

        //5 2 nd most paid employees
        System.out.println("2 nd most paid employees " + employees.stream()
                .sorted(Comparator.comparing((Employee e) -> e.getSalary())
                        .thenComparing(Employee::getAge)
                        .reversed()
                ).skip(1)
                .limit(1)
                .toList());

        //5 2 nd highest salary.
        System.out.println("2 nd salary " + employees.stream()
                .sorted(Comparator.comparing((Employee e) -> e.getSalary())
                        .thenComparing(Employee::getAge)
                        .reversed()
                ).skip(1)
                .limit(1)
                .map(Employee::getSalary)
                .toList());

        // 5 Find lowest 2 salaries
        System.out.println("lowest 2 salaries " + employees.stream()
                .sorted(Comparator.comparing((Employee e) -> e.getSalary())
                        .thenComparing(Employee::getAge)
                ).limit(2)
                .map(Employee::getSalary)
                .toList());

        // find higest paid emplyee in HR dept
        System.out.println("Highest paid employee in HR dept " + employees.stream()
                .filter(e -> e.getDepartment().equals("HR"))
                .max(Comparator.comparing(Employee::getSalary))
                .map(Employee::getName)
                .orElse("No employee found")
        );

        // gorup emps by department
        System.out.println("Group emps by department " + employees.stream()
                .collect(Collectors.groupingBy(e -> e.getDepartment())));

        //IMP: Count employees department wise
        System.out.println("Count employees department wise " + employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting())));

        //IMP: Average salary department wise
        System.out.println("Average salary department wise " + employees.stream()
                .collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.averagingDouble(Employee::getSalary))));

        //IMP: Maximium saalry dept wise
        System.out.println("Maximum salary department wise " + employees.stream()
                .collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.maxBy(Comparator.comparing(Employee::getSalary)))));

        //IMP: Find total salary department wise
        System.out.println("Total salary department wise " + employees.stream()
                .collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.summingDouble(Employee::getSalary))));

        //IMP: Find total salary department wise
        System.out.println("Total salary department wise " + employees.stream()
                .collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.summingDouble(Employee::getSalary))));

        //IMP: Find total salary department wise
        System.out.println("Avg salary department wise " + employees.stream()
                .collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.averagingDouble(Employee::getSalary))));

        //Partioining
        Map<Boolean, List<Employee>> partionedemps = employees.stream()
                .collect(Collectors.partitioningBy(e -> e.getAge() > 18));
        System.out.println("Adults " + partionedemps.get(true));
        System.out.println("Minors " + partionedemps.get(false));

        //Statistics

        //find totoal salary
//        System.out.println("Total salary " + employees.stream()
//                .reduce(0.0, (a,b) -> a.getSalary() + b.getSalary());
        System.out.println("Total salary " + employees.stream()
                .reduce(0.0, (a,b) -> a + b.getSalary(), (a,b) -> a + b));

        System.out.println("Total salary " + employees.stream()
                .mapToDouble(e -> e.getSalary())
                .sum());

        //Avergae salary
        System.out.println("Total salary " + employees.stream()
                .mapToDouble(e -> e.getSalary())
                .average());

        //Count employees in IT
        System.out.println("Count employees in IT " + employees.stream()
                .filter(e -> e.getDepartment().equals("IT"))
                .count());

        List<List<Integer>> listOfLists = List.of(
                List.of(1, 2, 3),
                List.of(4, 5),
                List.of(6, 7, 8, 9)
        );
        List<Integer> flattenedList = listOfLists.stream()
                .flatMap(e -> e.stream())
                .toList();
        System.out.println("Flattened list " + flattenedList);

        //Find all numbers from customer

        Customer customer = new Customer(List.of("123-456-7890", "987-654-3210", "555-555-5555"));
        List<String> allNumbers = customer.getPhoneNumbers().stream()
                .flatMap(number -> List.of(number).stream())
                .toList();
        System.out.println("All numbers from customer " + allNumbers);

        List<Developer> developers = List.of(
                new Developer(1, "Alice",
                        List.of("Java", "Spring Boot", "Kafka")),

                new Developer(2, "Bob",
                        List.of("React", "JavaScript", "TypeScript")),

                new Developer(3, "Charlie",
                        List.of("Java", "Docker", "AWS")),

                new Developer(4, "David",
                        List.of("Kafka", "Redis", "Spring Boot"))
        );

        System.out.println("All skills of developers " + developers.stream()
                .flatMap(dev -> dev.getSkills().stream())
                .distinct()
                .toList()
        );

        //Find all unique departments of employees
        System.out.println("All unique departments of employees " + employees.stream()
                .map(Employee::getDepartment)
                .distinct()
                .toList());

        //Sort unique product prices in descending order;
        List<Product> products = List.of(
                new Product(1, "Product A", 10.0),
                new Product(2, "Product B", 20.0),
                new Product(3, "Product C", 15.0),
                new Product(4, "Product D", 25.0),
                new Product(5, "Product E", 30.0)
        );
        System.out.println("Sort unique product prices in descending order " + products.stream()
                .map(Product::getPrice)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .toList()
        );


        //multiply all integers
        List<Integer> integers = List.of(1, 2, 3, 4, 5);
        System.out.println("Multiply all integers " + integers.stream()
                .reduce(1, (a, b) -> a * b)
        );

        //concatenate all employee name
        System.out.println("Concatenate all employee name " + employees.stream()
                .map(Employee::getName)
                .reduce("", (a, b) -> a + b)
        );

        //find longest string using reduce no sorting
        List<String> strings = List.of("apple", "banana", "cherry", "date", "elderberry");
        System.out.println("Longest string using reduce " + strings.stream()
                .reduce("", (a, b) -> a.length() > b.length() ? a : b)
        );

        System.out.println("Comma seperate employee names " + employees.stream()
                .reduce("", (a, b) -> a + b.getName() + ",", (a, b) -> a + b));

        //comma seperate employee names using joining
        System.out.println("Comma seperate employee names using joining " + employees.stream()
                .map(Employee::getName)
                .collect(Collectors.joining(","))
        );

        System.out.println("Employee sorted by many factors " + employees.stream()
                .sorted(Comparator.comparing(Employee::getDepartment)
                        .thenComparing(Employee::getSalary).reversed()
                        .thenComparing(Employee::getAge)
                        .thenComparing(Employee::getName))
                .toList()

        );

        //SUPER IMP: Find all the non repeating employee names in the list
        List<Employee> repeatingEmployees = List.of(
                new Employee(1, "John", "IT", 90000, 30),
                new Employee(2, "Alice", "HR", 70000, 25),
                new Employee(3, "Bob", "IT", 80000, 28),
                new Employee(4, "David", "Finance", 95000, 35),
                new Employee(5, "Emma", "HR", 85000, 32),
                new Employee(6, "Mike", "IT", 90000, 29),
                new Employee(7, "John", "IT", 90000, 30),
                new Employee(8, "Alice", "HR", 70000, 25)
        );
        System.out.println("Non repeating employee names " + repeatingEmployees.stream()
                .collect(Collectors.groupingBy(Employee::getName, Collectors.counting()))
                .entrySet().stream()
                        .filter(entry -> entry.getValue() == 1)
                        .map(Map.Entry::getKey)
                        .toList()
                );


        // IMP : TODO : Brutality Maximum
        // Department -> Avg sal ->sort avg sal by desc -> return dept name

        System.out.println("Department with maximum average salary " +
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)))
                        .entrySet().stream()
                        .sorted((a,b) -> (int) (b.getValue() - a.getValue()))
                        .map(Map.Entry::getKey)
                        .toList()
        );

    }
}
