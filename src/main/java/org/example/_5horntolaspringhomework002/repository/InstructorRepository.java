package org.example._5horntolaspringhomework002.repository;

import org.apache.ibatis.annotations.*;
import org.example._5horntolaspringhomework002.model.Instructor;
import org.example._5horntolaspringhomework002.model.request.InstructorRequest;

import java.util.List;

@Mapper
public interface InstructorRepository {

    @Select("SELECT * FROM instructors")
    @Results(id = "instructorMapping", value = {
            @Result(property = "instructorId", column = "instructor_id"),
            @Result(property = "instructorName", column = "instructor_name")
    })
    @Result(property = "instructorId", column = "instructor_id")
    List<Instructor> getAllInstructor();

    @Select("""
            SELECT * FROM instructors
            WHERE instructor_id = #{instructorId}
            """)
    @ResultMap("instructorMapping")
    Instructor findInstructorById(Integer instructorId);

    @Select("""
            INSERT INTO instructors (instructor_name, email) VALUES
            (#{req.instructorName}, #{req.email})
            RETURNING *
            """)
    @ResultMap("instructorMapping")
    Instructor saveInstructor(@Param("req") InstructorRequest instructorRequest);

    @Select("""
            UPDATE instructors
            SET instructor_name = #{req.instructorName}, email = #{req.email}
            WHERE instructor_id = #{instructorId}
            RETURNING *
            """)
    @ResultMap("instructorMapping")
    Instructor updateInstructorById(Integer instructorId,@Param("req") InstructorRequest instructorRequest);

    @Delete("DELETE FROM instructors WHERE instructor_id = #{id}")
    void deleteInstructorById(@Param("id") Integer instructorId);
}
