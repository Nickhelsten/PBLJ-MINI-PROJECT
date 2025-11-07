package com.example.dao;

import com.example.model.Course;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CourseDAO {
    @Autowired
    private SessionFactory sessionFactory;

    private Session session() {
        return sessionFactory.getCurrentSession();
    }

    public void save(Course c) { session().save(c); }
    public void update(Course c) { session().update(c); }
    public void delete(Course c) { session().delete(c); }

    public Course findById(int id) { return session().get(Course.class, id); }

    public List<Course> findAll() {
        return session().createQuery("from Course", Course.class).getResultList();
    }
}
