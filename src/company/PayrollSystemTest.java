package company;

import java.util.ArrayList;
import java.util.Scanner;

public class PayrollSystemTest {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

        showMenu();
        int option = in.nextInt();
        in.nextLine();
        while (option != 0) {
            switch (option) {
                case 1:
                    System.out.println("\nNEW SALARIED EMPLOYEE!");
                    System.out.print("\nENTER FIRST NAME: ");
                    String firstName1 = in.next();
                    System.out.print("\nENTER LAST NAME: ");
                    String lastName1 = in.next();
                    System.out.print("\nENTER SOCIAL SECURITY NUMBER: ");
                    String ssn1 = in.next();
                    System.out.print("\nENTER WEEKLY SALARY: ");
                    double weeklySalary = in.nextDouble();
                    in.nextLine();

                    SalariedEmployee salaried = new SalariedEmployee(firstName1, lastName1, ssn1, weeklySalary);
                    employees.add(salaried);
                    System.out.println("\nGREAT! NEW SALARIED EMPLOYEE ADDED!");
                    break;

                case 2:
                    System.out.println("\nNEW HOURLY EMPLOYEE!");
                    System.out.print("\nENTER FIRST NAME: ");
                    String firstName2 = in.next();
                    System.out.print("\nENTER LAST NAME: ");
                    String lastName2 = in.next();
                    System.out.print("\nENTER SOCIAL SECURITY NUMBER: ");
                    String ssn2 = in.next();
                    System.out.print("\nENTER HOURLY WAGE: ");
                    double wage = in.nextDouble();
                    System.out.print("\nENTER HOURS WORKED: ");
                    double hours = in.nextDouble();
                    in.nextLine();

                    HourlyEmployee hourly = new HourlyEmployee(firstName2, lastName2, ssn2, wage, hours);
                    employees.add(hourly);
                    System.out.println("\nGREAT! NEW HOURLY EMPLOYEE ADDED!");
                    break;

                case 3:
                    System.out.println("\nNEW COMMISSION EMPLOYEE!");
                    System.out.print("\nENTER FIRST NAME: ");
                    String firstName3 = in.next();
                    System.out.print("\nENTER LAST NAME: ");
                    String lastName3 = in.next();
                    System.out.print("\nENTER SOCIAL SECURITY NUMBER: ");
                    String ssn3 = in.next();
                    System.out.print("\nENTER GROSS SALES: ");
                    double grossSales = in.nextDouble();
                    System.out.print("\nENTER COMMISSION RATE (e.g., 0,05 for 5%): ");
                    double commissionRate = in.nextDouble();
                    in.nextLine();

                    ComissionEmployee commission = new ComissionEmployee(firstName3, lastName3, ssn3, grossSales, commissionRate);
                    employees.add(commission);
                    System.out.println("\nGREAT! NEW COMMISSION EMPLOYEE ADDED!");
                    break;

                case 4:
                    System.out.println("\nNEW BASE PLUS COMMISSION EMPLOYEE!");
                    System.out.print("\nENTER FIRST NAME: ");
                    String firstName4 = in.next();
                    System.out.print("\nENTER LAST NAME: ");
                    String lastName4 = in.next();
                    System.out.print("\nENTER SOCIAL SECURITY NUMBER: ");
                    String ssn4 = in.next();
                    System.out.print("\nENTER BASE SALARY: ");
                    double baseSalary = in.nextDouble();
                    System.out.print("\nENTER GROSS SALES: ");
                    double grossSales4 = in.nextDouble();
                    System.out.print("\nENTER COMMISSION RATE (e.g., 0,05 for 5%): ");
                    double commissionRate4 = in.nextDouble();
                    in.nextLine(); 

                    BasePlusComissionEmployee basePlus = new BasePlusComissionEmployee(firstName4, lastName4, ssn4, baseSalary, grossSales4, commissionRate4);
                    employees.add(basePlus);
                    System.out.println("\nGREAT! NEW BASE PLUS COMMISSION EMPLOYEE ADDED!");
                    break;

                default:
                    System.out.println("\nINVALID OPTION! PLEASE SELECT 1-4.");
                    break;
            }

            // PRINT LIST OS CURRENT EMPLOYEES AFTER EACH ADDITION
            System.out.println("\nCURRENT EMPLOYEES:");
            for (Employee emp : employees) {
                System.out.println(emp+"\n");
            }
            System.out.println();

            showMenu();
            option = in.nextInt();
            in.nextLine();
        }

        // FINAL SUMMARY
        System.out.println("\nPAYROLL SYSTEM SHUTDOWN.");
        System.out.println("FINAL EMPLOYEE SUMMARY:");
        double totalPayroll = 0.0;
        for (Employee emp : employees) {
            System.out.println(emp);
            totalPayroll += emp.earnings();
        }
        System.out.printf("\nTOTAL PAYROLL: $%.2f%n", totalPayroll);
        in.close();
    }

    private static void showMenu() {
        System.out.printf("|%30s|%n%n", "     PAYROLL SYSTEM     ");
        System.out.printf("[%20s]%n%n", "     SELECT TYPE OF WORKER     ");
        System.out.printf("[%s]%n", "0 - QUIT");
        System.out.printf("[%s]%n", "1 - SALARIED EMPLOYEE");
        System.out.printf("[%s]%n", "2 - HOURLY EMPLOYEE");
        System.out.printf("[%s]%n", "3 - COMMISSION EMPLOYEE");
        System.out.printf("[%s]%n", "4 - BASE PLUS COMMISSION EMPLOYEE");
        System.out.print("ENTER NUMBER 1-4 TO SELECT (0 TO QUIT): ");
    }
}
