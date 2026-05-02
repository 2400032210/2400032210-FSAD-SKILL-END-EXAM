package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Hospital h = new Hospital();
        h.setName("Apollo");
        h.setDescription("Multi Speciality");
        h.setDate(new Date());
        h.setStatus("Active");

        int id = (int) session.save(h);

        tx.commit();
        session.close();

        Session session2 = sf.openSession();
        Hospital h2 = session2.get(Hospital.class, id);

        System.out.println(h2.getId());
        System.out.println(h2.getName());
        System.out.println(h2.getDescription());
        System.out.println(h2.getDate());
        System.out.println(h2.getStatus());

        session2.close();
        sf.close();
    }
}