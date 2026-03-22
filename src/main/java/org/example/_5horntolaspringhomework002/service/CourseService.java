package org.example._5horntolaspringhomework002.service;

import ch.qos.logback.classic.spi.LoggingEventVO;
import org.example._5horntolaspringhomework002.model.Course;
import org.example._5horntolaspringhomework002.model.request.CourseRequest;

import java.util.List;

public interface CourseService {
    Course updateCourseById(Integer courseId, CourseRequest courseRequest);

    List<Course> getAllCourse();

    Course getCourseById(Integer courseId);

    Course createCourse(CourseRequest courseRequest);

    Boolean deleteCourseById(Integer courseId);
}
