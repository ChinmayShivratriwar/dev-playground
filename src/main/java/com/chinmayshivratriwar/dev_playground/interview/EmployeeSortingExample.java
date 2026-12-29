//package com.chinmayshivratriwar.dev_playground.interview;
//
//import java.util.*;
//
//public class EmployeeSortingExample {
//
//    public static void main(String[] args) {
//
//        List<Employee> employees = Arrays.asList(
//                new Employee(1, "John", "IT", 90000),
//                new Employee(2, "Alice", "HR", 70000),
//                new Employee(3, "Bob", "IT", 80000),
//                new Employee(4, "David", "Finance", 95000),
//                new Employee(5, "Emma", "HR", 85000),
//                new Employee(6, "Mike", "IT", 90000)
//        );
//
//        // TODO: Sort employees
//        // 1. Department ASC
//        // 2. Salary DESC
//        // 3. Name ASC
//
//        employees.sort((a, b) -> {
//            int departmentComparison = a.getDepartment().compareTo(b.getDepartment());
//            if (departmentComparison != 0) {
//                return departmentComparison;
//            }
//
//            int salaryComparison = Double.compare(b.getSalary(), a.getSalary());
//            if (salaryComparison != 0) {
//                return salaryComparison;
//            }
//
//            return a.getName().compareTo(b.getName());
//        });
//
//        employees.sort(
//                Comparator.comparing(Employee::getDepartment)
//                        .thenComparing(Comparator.comparing(Employee::getSalary).reversed())
//                        .thenComparing(Employee::getName)
//        );
//
//        employees = employees.stream()
//                .filter(a -> a.getSalary() > 50000)
//                .toList();
//        employees.forEach(System.out::println);
//
//        List<String> op = employees.stream()
//                .filter(a -> a.getSalary() > 50000)
//                .map(a -> a.getName())
//                .toList();
//
//        op.forEach(System.out::println);
//
//        Long op1 = employees.stream()
//                .filter(a -> a.getDepartment().equals("IT"))
//                .count();
//
//        System.out.println(op1);
//
//        Long avg = employees.stream()
//                .map(a -> a.getSalary() = Double.valueOf(a.getSalary()))
//                .reduce(0.0, (a, b) -> a + b) / employees.size();
//    }
//}
//
//class Employee {
//
//    private int id;
//    private String name;
//    private String department;
//    private double salary;
//
//    public Employee(int id, String name, String department, double salary) {
//        this.id = id;
//        this.name = name;
//        this.department = department;
//        this.salary = salary;
//    }
//
//    public int getId() {
//        return id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public String getDepartment() {
//        return department;
//    }
//
//    public double getSalary() {
//        return salary;
//    }
//
//    @Override
//    public String toString() {
//        return "Employee{" +
//                "id=" + id +
//                ", name='" + name + '\'' +
//                ", department='" + department + '\'' +
//                ", salary=" + salary +
//                '}';
//    }
//}
