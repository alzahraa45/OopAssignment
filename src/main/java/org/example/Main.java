package org.example;

public class Main {
    public static void main(String[] args) {
        Employee e[] = new Employee[3];

        e[0] = new Manager(1, 50000, "alzahraa");
        e[1] = new SalesPerson(2, 80000, "ahmed");
        e[2] = new Intern(3, 20000, "hussein");

        for (Employee emp : e) {
            if (emp instanceof Manager){
                System.out.println("manager");
            } else if (emp instanceof SalesPerson) {
                System.out.println("sales person");
            }else {
                System.out.println("intern");
            }
            emp.displayInfo();
            System.out.println("Total Salary: " + emp.calculateSalary());
            System.out.println("---------------");

        }
        System.out.println("Total Employees: " + Employee.getCount());
    }
}