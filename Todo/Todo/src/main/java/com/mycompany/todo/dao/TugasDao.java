package com.mycompany.todo.dao;

import com.mycompany.todo.model.Tugas;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.mycompany.todo.util.hibernateutil;
import org.hibernate.Transaction;

public class TugasDao {

    private SessionFactory sessionFactory;

    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }
    public void ubahNama(int id, String namaBaru) {
    try (Session session = hibernateutil.getSessionFactory().openSession()) {
        Transaction tx = session.beginTransaction();
        try {
            Tugas tugas = session.get(Tugas.class, id);
            if (tugas == null) {
                throw new IllegalArgumentException("Tugas tidak ditemukan");
            }
            tugas.setNamaTugas(namaBaru); // otomatis ter-update saat commit
            tx.commit();
        } catch (RuntimeException e) {
            tx.rollback();
            throw e;
        }
    }
}

    public boolean hapus(int id) {
        Session session = sessionFactory.getCurrentSession();
        Tugas tugas = session.get(Tugas.class, id);
        if (tugas == null) {
            return false;
        }
        session.delete(tugas);
        return true;
    }
}