package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;
import java.util.Scanner;

public class clientdemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(course.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session s = sf.openSession();

        Transaction t = s.beginTransaction();

        course c = new course();
        c.setName("FSAD");
        c.setDescription("super course");
        c.setDate(new Date());
        c.setStatus("Full Active");

        s.save(c);
        t.commit();

        System.out.println("Inserted ID: " + c.getId());

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        course x = s.get(course.class, id);

        if(x != null)
        {
            System.out.println(x.getId());
            System.out.println(x.getName());
            System.out.println(x.getDescription());
            System.out.println(x.getDate());
            System.out.println(x.getStatus());
        }
        else
        {
            System.out.println("Not Found");
        }

        s.close();
        sf.close();
    }
}