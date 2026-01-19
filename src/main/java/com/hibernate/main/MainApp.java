package com.hibernate.main;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.entity.Student;
import com.hibernate.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();
        
        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        System.out.print("Enter Email: ");
        String email = sc.next();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student s = new Student();
        s.setId(id);
        s.setName(name);
        s.setAge(age); 
        s.setMarks(marks);
        s.setEmail(email);

        session.save(s);   
        tx.commit();

        session.close();
        sc.close();

        System.out.println("Student inserted into MySQL successfully!");
    }
}
