package org.example;

public class Employee  extends Person{
    String surname ;
    String department ;
    String city;

    public Employee(String name, String surname, int age ,String department, String city ){
        super(name,age);
        this.surname = surname;
        this.department = department;
        this.city = city;
    }
    void print() {
        System.out.println("Name:" + name);
        System.out.println("Surname:" + surname);
        System.out.println("Age:" + age);
        System.out.println("Department:" + department);
        System.out.println("City:" + city);

    }


}