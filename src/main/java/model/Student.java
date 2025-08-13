package model;

import base.model.BaseModel;

public class Student extends BaseModel <Integer> {
    //int -- basemodel
    private String name;
    private String email;
    private int age;

    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public Student(int age, String email, String name) {
        this.age = age;
        this.email = email;
        this.name = name;
    }

    public Student(int id, String name, String email, int age) {
        this.setId(id);

        //super => parent method
        //this => all method
        //      super.setId(id);

        this.age = age;
        this.email = email;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
