package org.example._5horntolaspringhomework002.repository;

import org.apache.ibatis.annotations.*;
import org.example._5horntolaspringhomework002.model.Course;
import org.example._5horntolaspringhomework002.model.request.CourseRequest;
import org.example._5horntolaspringhomework002.model.request.InstructorRequest;

import java.util.List;

@Mapper
public interface CourseRepository {

    @Results(id = "CourseMapping", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "instructor", column = "instructor_id",
            one = @One(select = "org.example._5horntolaspringhomework002.repository.InstructorRepository.findInstructorById")
            )
    })
    @Select("SELECT * FROM courses")
    List<Course> getAllCourse();

    @Select("""
            SELECT * FROM courses
            WHERE course_id = #{courseId}
            """)
    @ResultMap("CourseMapping")
    Course findCourseById(Integer courseId);

    @Select("""
            UPDATE courses
            SET course_name = #{req.courseName}, description = #{req.description},instructor_id = #{req.instructorId}
            WHERE course_id = #{courseId}
            RETURNING *
            """)
    @ResultMap("CourseMapping")
    Course updateCourseById(Integer courseId,@Param("req") CourseRequest courseRequest);

    @Select("""
            INSERT INTO courses
            VALUES (DEFAULT,#{req.courseName}, #{req.description}, #{req.instructorId})
            RETURNING *
            """)
    @ResultMap("CourseMapping")
    Course createCourse(@Param("req") CourseRequest courseRequest);

    @ResultMap("CourseMapping")
    @Delete("""
            DELETE FROM courses where course_id = #{courseId};
            """)
    Boolean deleteCourseById(Integer courseId);
}
