import java.io.*;
import java.util.*;

public class Main {

    // Part a: Autoboxing and Unboxing Sum
    static void autoboxingSum() {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        System.out.println("Enter integers separated by space:");
        String[] inputs = sc.nextLine().split(" ");
        for (String s : inputs) {
            Integer num = Integer.parseInt(s);
            list.add(num);
        }
        int sum = 0;
        for (Integer i : list) {
            sum += i;
        }
        System.out.println("Sum: " + sum);
    }

    // Student class for Part b
    static class Student implements Serializable {
        String studentID;
        String name;
        String grade;

        Student(String studentID, String name, String grade) {
            this.studentID = studentID;
            this.name = name;
            this.grade = grade;
        }

        public String toString() {
            return "StudentID: " + studentID + ", Name: " + name + ", Grade: " + grade;
        }
    }

    // Part b: Serialization and Deserialization
    static void studentSerialization() {
        Student student = new Student("S001", "John Doe", "A");
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.ser"))) {
            oos.writeObject(student);
        } catch (IOException e) {
            e.printStackTrace();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.ser"))) {
            Student s = (Student) ois.readObject();
            System.out.println(s);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // Employee class for Part c
    static class Employee {
        String name;
        String id;
        String designation;
        double salary;

        Employee(String name, String id, String designation, double salary) {
            this.name = name;
            this.id = id;
            this.designation = designation;
            this.salary = salary;
        }

        public String toString() {
            return name + "," + id + "," + designation + "," + salary;
        }

        static Employee fromString(String line) {
            String[] parts = line.split(",");
            return new Employee(parts[0], parts[1], parts[2], Double.parseDouble(parts[3]));
        }
    }

    // Part c: Employee Management System
    static void employeeManagement() {
        Scanner sc = new Scanner(System.in);
        final String FILE_NAME = "employees.txt";
        while (true) {
            System.out.println("1. Add an Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter ID: ");
                String id = sc.nextLine();
                System.out.print("Enter designation: ");
                String designation = sc.nextLine();
                System.out.print("Enter salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();
                Employee emp = new Employee(name, id, designation, salary);
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
                    bw.write(emp.toString());
                    bw.newLine();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("Employee added.");
            } else if (choice == 2) {
                try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        Employee emp = Employee.fromString(line);
                        System.out.println("Name: " + emp.name + ", ID: " + emp.id + ", Designation: " + emp.designation + ", Salary: " + emp.salary);
                    }
                } catch (IOException e) {
                    System.out.println("No employee records found.");
                }
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nChoose part to run:");
            System.out.println("1. Sum of Integers Using Autoboxing");
            System.out.println("2. Serialization and Deserialization of Student");
            System.out.println("3. Employee Management System");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1 -> autoboxingSum();
                case 2 -> studentSerialization();
                case 3 -> employeeManagement();
                case 4 -> {
                    System.out.println("Program terminated.");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
