package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo
{
 public static void main(String[] args)
 {
  SessionFactory sf = new Configuration().configure().buildSessionFactory();
  Session session = sf.openSession();

  session.beginTransaction();

  Library lib = new Library();
  lib.setName("Java Book");
  lib.setDescription("Programming Book");
  lib.setDate(new Date());
  lib.setStatus("Available");

  session.save(lib);

  System.out.println("Record Inserted");

  session.getTransaction().commit();

  session.beginTransaction();

  Library l = session.get(Library.class,1);
  if(l!=null)
  {
   session.delete(l);
   System.out.println("Record Deleted");
  }

  session.getTransaction().commit();

  session.close();
 }
}