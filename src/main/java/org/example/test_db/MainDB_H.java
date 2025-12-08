package org.example.test_db;

import org.example.demo.Command;
import org.example.demo.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class MainDB_H {
    public static void main(String[] args) {
        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().getCurrentSession();
            transaction = session.beginTransaction();

            Command command1 = new Command("ADD", "R1", "R2");
            session.persist(command1);

            Command command2 = new Command("MOV", "R3", "5");
            session.persist(command2);

            transaction.commit();
            System.out.println("Команда сохранена: " + command1);
            System.out.println("Команда сохранена: " + command2);
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }

        try {
            session = HibernateUtil.getSessionFactory().getCurrentSession();
            transaction = session.beginTransaction();
            List<Command> commands = session.createQuery("FROM Command", Command.class).getResultList();
            commands.forEach(System.out::println);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }


    }
}
