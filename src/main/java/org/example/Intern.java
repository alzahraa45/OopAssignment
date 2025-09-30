package org.example;

public class Intern extends Employee{
    public Intern(int id, double baseSalary, String name) {
        super(id, baseSalary, name);
    }

    @Override
    public double calculateSalary() {
        return 3000;
    }
}
