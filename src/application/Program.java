package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Employee;

public class Program {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Employee emp = new Employee();

        IO.print("Name: ");
        emp.name = sc.nextLine();
        IO.print("Gross Salary: ");
        emp.grossSalary = sc.nextDouble();
        IO.print("Tax: ");
        emp.tax = sc.nextDouble();

        IO.println();
        IO.print("Employee: " + emp);
        IO.println();
        IO.print("Which percentage to increase salary?");
        double percentage = sc.nextDouble();

        emp.increaseSalary(percentage);

        IO.println();
        IO.println("Updated data: " + emp);
    }



}