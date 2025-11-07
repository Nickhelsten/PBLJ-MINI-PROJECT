package com.example.service;

import com.example.dao.CourseDAO;
import com.example.dao.StudentDAO;
import com.example.model.Course;
import com.example.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentDAO studentDAO;

    @Autowired
    private CourseDAO courseDAO;

    @Transactional
    public Student addStudent(String name, double initialBalance) {
        Student s = new Student(name, initialBalance);
        studentDAO.save(s);
        return s;
    }

    @Transactional(readOnly = true)
    public List<Student> listStudents() {
        return studentDAO.findAll();
    }

    @Transactional
    public void updateStudentName(int id, String newName) {
        Student s = studentDAO.findById(id);
        if (s == null) throw new RuntimeException("Student not found: " + id);
        s.setName(newName);
        studentDAO.update(s);
    }

    @Transactional
    public void deleteStudent(int id) {
        Student s = studentDAO.findById(id);
        if (s == null) throw new RuntimeException("Student not found: " + id);
        studentDAO.delete(s);
    }

    @Transactional
    public void assignCourse(int studentId, int courseId) {
        Student s = studentDAO.findById(studentId);
        Course c = courseDAO.findById(courseId);
        if (s == null) throw new RuntimeException("Student not found: " + studentId);
        if (c == null) throw new RuntimeException("Course not found: " + courseId);
        studentDAO.assignCourse(s, c);
    }

    @Transactional
    public Course addCourse(String name, int duration) {
        Course c = new Course(name, duration);
        courseDAO.save(c);
        return c;
    }
}
