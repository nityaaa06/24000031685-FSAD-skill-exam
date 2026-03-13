package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{
 public static void main(String[] args)
 {

  SessionFactory sf = new Configuration().configure().buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  // Insert record
  Delivery d = new Delivery();
  d.setId(101);
  d.setName("Laptop Delivery");
  d.setDate(new Date());
  d.setStatus("Shipped");

  session.save(d);

  tx.commit();

  // Delete using HQL positional parameter
  Transaction tx2 = session.beginTransaction();

  Query q = session.createQuery("delete from Delivery where id=?1");
  q.setParameter(1,101);

  q.executeUpdate();

  tx2.commit();

  session.close();
  sf.close();
 }
}
