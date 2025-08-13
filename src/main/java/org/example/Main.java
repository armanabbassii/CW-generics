package org.example;

import model.Student;
import repository.impl.StudentRepositoryImpl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Student student0 = new Student(20,"arma@adsf", "arman");
//        Student student1 = new Student(25,"arma@ad23sf", "arman2");

        StudentRepositoryImpl studentRepository = new StudentRepositoryImpl();
//        studentRepository.save(student0);
//        studentRepository.save(student1);
//        System.out.println("student correctly added : )");
//        studentRepository.delete(1);


        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "Ali", "ali@example.com", 5));
        students.add(new Student(2, "Sara", "sara@example.com", 3));
        students.add(new Student(3, "Reza", "reza@example.com", 2));
        students.add(new Student(4, "Mina", "mina@example.com", 2));
        students.add(new Student(5, "Omid", "omid@example.com", 19));
        students.add(new Student(6, "Neda", "neda@example.com", 24));
        students.add(new Student(7, "Amir", "amir@example.com", 20));
        students.add(new Student(8, "Leila", "leila@example.com", 22));
        students.add(new Student(9, "Hossein", "hossein@example.com", 21));
        students.add(new Student(10, "Maryam", "maryam@example.com", 30));

//
//        students.forEach( student -> student.setAge(student.getAge() + 1));
//        students.stream().sorted(Comparator.comparingInt(Student::getAge)).forEach(System.out::println);
//
//        List<Student> studentList = students.stream().filter(student -> student.getAge() >= 10).collect(Collectors.toList());
//        System.out.println(studentList);

        students.stream().map(student -> student.getName().toUpperCase()).forEach(System.out::println);

        students.forEach(student -> student.setName(student.getName().toUpperCase()));
        System.out.println(students);

//        students.forEach();
        }
    }