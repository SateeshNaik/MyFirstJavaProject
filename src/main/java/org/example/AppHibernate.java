package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


import java.util.Scanner;

public class AppHibernate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name and phone Number");
        Student s1=new Student(sc.next(),sc.nextInt());

        Configuration configuration=new Configuration();
        configuration.configure("hibernate.cfg.xml");

        SessionFactory sessionFactory= configuration.buildSessionFactory();

        Session session=sessionFactory.openSession();

        Transaction transaction=session.beginTransaction();
        session.persist(s1);
        transaction.commit();
        session.close();
        sessionFactory.close();

    }
}
