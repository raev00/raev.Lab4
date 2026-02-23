
package org.example;

public class Person {
    String name ;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }
    void print(){
        System.out.println("Name: " + name + ", Age: " + age);
    }
}