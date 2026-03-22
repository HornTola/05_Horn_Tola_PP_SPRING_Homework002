package org.example._5horntolaspringhomework002.service.impl;

import lombok.RequiredArgsConstructor;
import org.example._5horntolaspringhomework002.model.Student;
import org.example._5horntolaspringhomework002.model.request.StudentRequest;
import org.example._5horntolaspringhomework002.repository.StudentCourseRepository;
import org.example._5horntolaspringhomework002.repository.StudentRepository;
import org.example._5horntolaspringhomework002.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentCourseRepository studentCourseRepository;

    @Override
    public List<Student> getAllStudent() {
        return studentRepository.findAllStudent();
    }

    @Override
    public Student getStudentById(Integer studentId) {
        return studentRepository.findStudentById(studentId);
    }

    @Override
    public Student updateStudentById(Long studentId, StudentRequest studentRequest) {
        return studentRepository.updateStudentById(studentId, studentRequest);
    }

    @Override
    public Student createStudent(StudentRequest studentRequest) {
        Student student = studentRepository.createStudent(studentRequest);

        if (studentRequest.getCourseId() != null) {
            for (Integer courseId : studentRequest.getCourseId()){
                studentCourseRepository.saveStudentCourse(student.getStudentId(), courseId);
            }
        }
        return getStudentById(student.getStudentId());
    }

    @Override
    public void deleteStudentById(Integer studentId) {
        studentCourseRepository.deleteStudentCourses(studentId);
        studentRepository.deleteStudent(studentId);
    }
}
