package org.example;

public class Manager extends Employee{
    private double bouns;
    public Manager(int id, double baseSalary, String name) {
        super(id, baseSalary, name);
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary()+bouns;
    }

}
