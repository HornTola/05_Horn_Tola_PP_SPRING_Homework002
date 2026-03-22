package org.example._5horntolaspringhomework002.service;

import org.example._5horntolaspringhomework002.model.Student;
import org.example._5horntolaspringhomework002.model.request.StudentRequest;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudent();

    Student getStudentById(Integer studentId);

    Student updateStudentById(Long studentId, StudentRequest studentRequest);

    Student createStudent(StudentRequest studentRequest);

    void deleteStudentById(Integer studentId);
}
