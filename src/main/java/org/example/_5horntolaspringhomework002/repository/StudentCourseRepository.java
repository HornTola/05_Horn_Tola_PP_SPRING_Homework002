package org.example._5horntolaspringhomework002.repository;

import org.apache.ibatis.annotations.*;
import org.example._5horntolaspringhomework002.model.Course;

import java.util.List;

@Mapper
public interface StudentCourseRepository {
    @Results(id = "scMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName",column = "course_name"),
            @Result(property = "instructor", column = "instructor_id",
            one = @One(select = "org.example._5horntolaspringhomework002.repository.InstructorRepository.findInstructorById"))
    })
    @Select("""
            SELECT course.* FROM courses course
            INNER JOIN student_course sc ON course.course_id = sc.course_id
            WHERE sc.student_id = #{studentId}
            """)
    List<Course> getCourseByStudentId(Long studentId);

    @Insert("""
         INSERT INTO student_course(student_id, course_id)
         VALUES (#{studentId}, #{courseId})
    """)
    void saveStudentCourse(Integer studentId, Integer courseId);

    @Delete("DELETE FROM student_course WHERE student_id = #{studentId}")
    void deleteStudentCourses(Integer studentId);
}
