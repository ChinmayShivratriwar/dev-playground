package com.chinmayshivratriwar.dev_playground.stream;

import java.util.Comparator;
import java.util.List;

public class Easy {

    public static void main(String[] args) {
        List<Integer> intList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        //1 Find all Even from List using stream
        System.out.println("All Even " + intList.stream().filter(x -> x % 2 == 0).toList());

        //2 Find all odd from List using stream
        System.out.println("All Odd " + intList.stream().filter(x -> x % 2 != 0).toList());

        //3 Find all greater than 9 from List using stream
        System.out.println("All > 9 " + intList.stream().filter(x -> x > 9).toList());

        List<String> strList = List.of("Dragon fruit", "mucleblaze", "batman", "pimntola", "apple", "banana", "cherry", "date", "elderberry", "fig", "grape", "apple", "cherry", "fig", " ");

        //4 Find all string starting with 'a' from List using stream
        System.out.println("Starts with A " + strList.stream().filter(x -> x.toLowerCase().startsWith("a")).toList());

        //5 Find all string ends with 'n' from List using stream
        System.out.println("Ends with N " + strList.stream().filter(x -> x.toLowerCase().endsWith("n")).toList());

        //6 remove all empty string from List using stream
        System.out.println("Remove all empty " + strList.stream().filter(x -> x != " ").toList());

        //7 remove all null string from List using stream
        System.out.println("remove all null " + strList.stream().filter(x -> x != null).toList());

        List<Employee> employees = List.of(
                new Employee(1, "John", "IT", 90000, 18),
                new Employee(2, "Alice", "HR", 70000, 25),
                new Employee(3, "Bob", "IT", 80000, 30),
                new Employee(4, "David", "Finance", 95000, 35),
                new Employee(5, "Emma", "HR", 85000, 40),
                new Employee(6, "Mike", "IT", 90000, 45),
                new Employee(7, "Zara", "Finance", 95000, 50),
                new Employee(8, "Liam", "HR", 85000, 55)
        );

        //8. Find employees older than 30 and salary greater than 80000
        System.out.println("Employee greter than 30  and sal greter than 80k " + employees.stream().filter(x -> x.getAge() > 30 && x.getSalary() > 80000).toList());

        List<Product> products = List.of(
                new Product(1, "Laptop", 1200.00),
                new Product(2, "Smartphone", 800.00),
                new Product(3, "Tablet", 400.00),
                new Product(4, "Monitor", 300.00),
                new Product(5, "Keyboard", 50.00),
                new Product(6, "Mouse", 30.00)
        );

        //9 Products costing more than 1000
        System.out.println("Products costing more than 1000 " + products.stream().filter(x -> x.getPrice() > 1000).toList());

        //10 String length greter than 5
        System.out.println("String length greter than 5 " + strList.stream().filter(x -> x != null && x.length() > 5).toList());

        //11 convert all to uppercase
        System.out.println("All Uppercase " + strList.stream().map(x -> x.toUpperCase()).toList());

        //12 convert all to uppercase
        System.out.println("All Lowercase " + strList.stream().map(x -> x.toLowerCase()).toList());

        //13 get Lengths of every string
        System.out.println("All lengths " + strList.stream().map(x -> x + " " + x.length()).toList());

        List<String> numberList = List.of("1", "2", "3", "4", "5", "6", "7", "8", "9", "10");

        //14 convert all string to integer
        System.out.println("All String to Integer " + numberList.stream().map(x -> Integer.valueOf(x)).toList());

        //15 get employee names
        System.out.println("All emplyee names " + employees.stream().map(x -> x.getName()).toList());

        //15 get employee slary
        System.out.println("All emplyee salary " + employees.stream().map(x -> x.getSalary()).toList());

        //17. Square every integer.
        System.out.println("All Integer Square " + intList.stream().map(x -> x * x).toList());

        //18. Cube every integer.
        System.out.println("All Integer Cube " + intList.stream().map(x -> x * x * x).toList());

        //19. Add 10 to every number.
        System.out.println("All Integer Add 10 " + intList.stream().map(x -> x + 10).toList());

        //20. Convert every string into its first character.
        System.out.println("All String First Character " + strList.stream().map(x -> x.charAt(0)).toList());

        //Sorting

        // 21. Sort integers ascending.
        System.out.println("All Integer Ascending " + intList.stream().sorted().toList());

        // 22. Sort integers descending.
        System.out.println("All Integer Descending " + intList.stream().sorted((a, b) -> b - a).toList());
        System.out.println("All Integer Descending " + intList.stream().sorted(Comparator.reverseOrder()).toList());

        // 23. Sort strings alphabetically
        System.out.println("All String Alphabetically " + strList.stream().sorted().toList());

        // 23. Sort strings by in reverse lapahtebical
        System.out.println("All String Reverse Alphabetically " + strList.stream().sorted(Comparator.reverseOrder()).toList());

        // 23. Sort strings by length
        System.out.println("All String By Length " + strList.stream().sorted((a, b) -> a.length() - b.length()).toList());

        // 24. Sort employees by salary ascending
        System.out.println("All Employee By Salary Ascending " + employees.stream().sorted(Comparator.comparing(Employee::getSalary)).toList());
        System.out.println("All Employee By Salary Ascending " + employees.stream().sorted((a, b) -> (int) (a.getSalary() - b.getSalary())).toList());

        // 24. Sort employees by salary descending
        System.out.println("All Employee By Salary descedning " + employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).toList());
        System.out.println("All Employee By Salary descending " + employees.stream().sorted((a, b) -> (int) (b.getSalary() - a.getSalary())).toList());

        //25. Sort employees by age ascending
        System.out.println("All Employee By Age Ascending " + employees.stream().sorted(Comparator.comparing(Employee::getAge)).toList());

        //27. Sort by dept then salary then name
        System.out.println("All Employee By Dept then Salary then Name " + employees.stream().sorted(
                Comparator.comparing(Employee::getDepartment)
                        .thenComparing(Comparator.comparing(Employee::getSalary).reversed())
                        .thenComparing(Employee::getName)
        ).toList());

        //28. Reverse alphabetical sorting.
        System.out.println("All String Reverse Alphabetically " + strList.stream().sorted(Comparator.reverseOrder()).toList());

        //29. Sort products by price descending.
        System.out.println("All Product By Price Descending " + products.stream().sorted(Comparator.comparing(Product::getPrice).reversed()).toList());

        //30. Sort by name ignoring case.
        System.out.println("All String By Name Ignoring Case " + strList.stream().sorted(String.CASE_INSENSITIVE_ORDER).toList());

        //31 Remove duplicate integers
        List<Integer> duplicateIntList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 1, 2, 3, 4, 5);
        System.out.println("All Integer Distinct " + duplicateIntList.stream().distinct().toList());

        //32 Remove duplicate strings
        List<String> duplicateStrList = List.of("apple", "banana", "cherry", "date", "elderberry", "fig", "grape", "apple", "cherry", "fig");
        System.out.println("All String Distinct " + duplicateStrList.stream().distinct().toList());

        //35. Count distinct numbers..
        System.out.println("Count Distinct Numbers " + duplicateIntList.stream().distinct().count());

        //36. Count distinct names.
        System.out.println("Count Distinct Names " + duplicateStrList.stream().distinct().count());

        //37. Count distinct Employees
        System.out.println("Count Distinct Employees " + employees.stream().distinct().count());

        //35. Remove duplicates employees
        System.out.println("All Employee Distinct " + employees.stream().distinct().toList());

        //36. Count employees.
        System.out.println("Count Employees " + employees.stream().count());

        //37. Count employees above salary 50k.
        System.out.println("Count Employees Above Salary 50k " + employees.stream().filter(e -> e.getSalary() > 50000).count());

        //38. Count even numbers.
        System.out.println("Count Even Numbers " + intList.stream().filter(x -> x % 2 == 0).count());

        //39. Count names starting with J.
        System.out.println("Count Names Starting with J " + employees.stream().filter(e -> e.getName().startsWith("J")).count());

        //40. Count empty strings.
        System.out.println("Count Empty Strings " + strList.stream().filter(e -> e.isEmpty()).count());

        //41. Match if all employees asre adults
        System.out.println("All Employees are Adults " + employees.stream().allMatch(e -> e.getAge() >= 18));

        //42. Check if any employee earns above 1 lakh.
        System.out.println("Any Employee earns above 1 lakh " + employees.stream().anyMatch(e -> e.getSalary() > 100000));

        //43. Check if no employee has negative salary.
        System.out.println("No Employee has negative salary " + employees.stream().noneMatch(e -> e.getSalary() < 0));

        //44. Check if any string is empty.
        System.out.println("Any String is Empty " + strList.stream().anyMatch(e -> e.isEmpty()));

        //45. Check if all strings are uppercase.
        System.out.println("All Strings are Uppercase " + strList.stream().allMatch(e -> e.equals(e.toUpperCase())));

        //46. Find first employee with salary >100k.
        System.out.println("First Employee with Salary > 100k " + employees.stream().filter(e -> e.getSalary() > 100000).findFirst().orElse(null));

        //47. Find any even number.
        System.out.println("Any Even Number " + intList.stream().filter(x -> x % 2 == 0).findAny().orElse(null));

        //48. Find maximum integer.`
        System.out.println("Maximum Integer " + intList.stream().sorted().max(Comparator.comparing((a) -> a)).orElse(null));
        System.out.println("Maximum Integer " + intList.stream().sorted().max((a,b) -> a-b).orElse(null));

        //49. Find minimum integer.
        System.out.println("Minimum Integer " + intList.stream().sorted().min(Integer::compareTo).orElse(null));

        // 50. Find the longest string
        System.out.println("Longest String " + strList.stream().sorted((a, b) -> b.length() - a.length()).findFirst().orElse(null));


    }
}