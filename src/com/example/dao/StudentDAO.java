package com.example.dao;

import com.example.model.Student;
import com.example.model.Course;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDAO {
    @Autowired
    private SessionFactory sessionFactory;

    private Session session() {
        return sessionFactory.getCurrentSession();
    }

    public void save(Student s) { session().save(s); }
    public void update(Student s) { session().update(s); }
    public void delete(Student s) { session().delete(s); }

    public Student findById(int id) { return session().get(Student.class, id); }

    public List<Student> findAll() {
        return session().createQuery("from Student", Student.class).getResultList();
    }

    public void assignCourse(Student s, Course c) {
        s.setCourse(c);
        session().update(s);
    }
}
