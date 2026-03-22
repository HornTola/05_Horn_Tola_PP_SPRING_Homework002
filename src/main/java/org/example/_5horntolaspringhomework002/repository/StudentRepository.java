package org.example._5horntolaspringhomework002.repository;

import org.apache.ibatis.annotations.*;
import org.example._5horntolaspringhomework002.model.Student;
import org.example._5horntolaspringhomework002.model.request.StudentRequest;

import java.util.List;

@Mapper
public interface StudentRepository {

    //---
    @Results(id = "studentMapping", value = {
            @Result(property = "studentId", column = "student_id"),
            @Result(property = "studentName", column = "student_name"),
            @Result(property = "phoneNumber", column = "phone_number"),
            @Result(property = "course", column = "student_id",
                    many = @Many(select = "org.example._5horntolaspringhomework002.repository.StudentCourseRepository.getCourseByStudentId")
            )
    })
    @Select("SELECT * FROM students")
    List<Student> findAllStudent();

    //---
    @ResultMap("studentMapping")
    @Select("""
            SELECT * FROM students
            WHERE student_id = #{studentId}
            """)
    Student findStudentById(Integer studentId);

    @Select("""
    INSERT INTO students (student_name, email, phone_number) 
    VALUES (#{req.studentName}, #{req.email}, #{req.phoneNumber})
    RETURNING *
    """)
    @ResultMap("studentMapping")
    Student createStudent(@Param("req") StudentRequest studentRequest);

    @Select("""
    UPDATE students
    SET student_name = #{req.studentName}, 
        email = #{req.email}, 
        phone_number = #{req.phoneNumber}
    WHERE student_id = #{id}
    RETURNING *
    """)
    @ResultMap("studentMapping")
    Student updateStudentById(@Param("id") Long studentId, @Param("req") StudentRequest studentRequest);

    @Delete("DELETE FROM students WHERE student_id = #{studentId}")
    void deleteStudent(Integer studentId);
}
