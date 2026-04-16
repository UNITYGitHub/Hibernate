package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Student s1 = new Student();
//        s1.setName("Bushan");
//        s1.setAge(25);
//        s1.setRollnumber(2323);

        Laptop l1 = new Laptop();
        l1.setLid(1);
        l1.setBrand("HP");
        l1.setRam(8);
        l1.setModel("pavillion");

        Laptop l2 = new Laptop();
        l2.setLid(2);
        l2.setBrand("Dell");
        l2.setRam(16);
        l2.setModel("Inspiron");

        Alien a1 = new Alien();
        a1.setAid(103);
        a1.setAname("Pankaj");
        a1.setTech("Java");
        a1.setLaptops(Arrays.asList(l1,l2));

        l1.setAlien(a1);
        l2.setAlien(a1);

        Alien a2 = new Alien();

//        Student s2 = null;

//        Configuration cfg = new Configuration();
//        cfg.addAnnotatedClass(org.example.Student.class);
//        cfg.configure();

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(org.example.Alien.class)
                .addAnnotatedClass(org.example.Laptop.class)
                .configure()
                .buildSessionFactory(); //cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();

//        session.persist(s1); // to add data


//        s2=session.get(Student.class,2325);
//        session.merge(s1); to add and update

        session.persist(a1);
        session.persist(l1);
        session.persist(l2);

//        session.remove(s1); // to remove data



        a2=session.get(Alien.class,103);

        transaction.commit();

        session.close();
        sf.close();

        System.out.println(a2);
    }
}