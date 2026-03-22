package org.example._5horntolaspringhomework002.service.impl;

import lombok.RequiredArgsConstructor;
import org.example._5horntolaspringhomework002.model.Course;
import org.example._5horntolaspringhomework002.model.request.CourseRequest;
import org.example._5horntolaspringhomework002.repository.CourseRepository;
import org.example._5horntolaspringhomework002.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Override
    public Course updateCourseById(Integer courseId, CourseRequest courseRequest) {
        return courseRepository.updateCourseById(courseId, courseRequest);
    }

    @Override
    public List<Course> getAllCourse() {
        return courseRepository.getAllCourse();
    }

    @Override
    public Course getCourseById(Integer courseId) {
        return courseRepository.findCourseById(courseId);
    }

    @Override
    public Course createCourse(CourseRequest courseRequest) {
        return courseRepository.createCourse(courseRequest);
    }

    @Override
    public Boolean deleteCourseById(Integer courseId) {
        return courseRepository.deleteCourseById(courseId);
    }
}
