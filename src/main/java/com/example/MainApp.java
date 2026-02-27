package com.example;

import com.example.config.AppConfig;
import com.example.model.Employee;
import com.example.service.EmployeeService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        EmployeeService service =
                context.getBean(EmployeeService.class);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add");
            System.out.println("2. View");
            System.out.println("3. Delete");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter id: ");
                int id = sc.nextInt();
                System.out.print("Enter name: ");
                String name = sc.next();
                System.out.print("Enter salary: ");
                double salary = sc.nextDouble();

                service.addEmployee(new Employee(id, name, salary));
            }

            else if (choice == 2) {
                service.getEmployees().forEach(System.out::println);
            }

            else if (choice == 3) {
                System.out.print("Enter id to delete: ");
                int id = sc.nextInt();
                service.deleteEmployee(id);
            }

            else {
                break;
            }
        }
    }
}