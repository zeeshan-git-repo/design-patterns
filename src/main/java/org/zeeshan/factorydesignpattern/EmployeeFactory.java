package org.zeeshan.factorydesignpattern;

public class EmployeeFactory {
    public static Employee getEmployeeSalary(String empType) {
        if (empType.trim().equalsIgnoreCase("ANDROID DEVELOPER")) {
            return new AndroidDeveloper();
        } else if (empType.trim().equalsIgnoreCase("WEB DEVELOPER")) {
            return new WebDeveloper();
        } else {
            return null;
        }
    }

}
