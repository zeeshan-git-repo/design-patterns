package org.zeeshan.factorydesignpattern;

import java.util.Scanner;

public class SalaryPortal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter employee type: ANDROID DEVELOPER / WEB DEVELOPER");
        String empType = sc.nextLine();
        Employee employee = EmployeeFactory.getEmployeeSalary(empType);
        System.out.println("Salary of " + empType + " is : " + employee.salary());
    }

}
