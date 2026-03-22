package org.example._5horntolaspringhomework002.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.example._5horntolaspringhomework002.model.Course;
import org.example._5horntolaspringhomework002.model.Instructor;
import org.example._5horntolaspringhomework002.model.Student;
import org.example._5horntolaspringhomework002.model.request.CourseRequest;
import org.example._5horntolaspringhomework002.model.request.InstructorRequest;
import org.example._5horntolaspringhomework002.model.response.ApiResponse;
import org.example._5horntolaspringhomework002.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public List<Course> getAllCourse(){
        return courseService.getAllCourse();
    }

    @Operation(summary = "Get Course by id")
    @GetMapping("/{courseId}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable Integer courseId) {

        if (courseService.getCourseById(courseId) != null) {
            ApiResponse response = ApiResponse.builder()
                    .timestamp(LocalDateTime.now())
                    .message("Get Instructor By ID " + courseId + " Successfully")
                    .status(HttpStatus.OK)
                    .payload(courseService.getCourseById(courseId))
                    .build();

            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Update Course by id")
    @PutMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> updateCourseById(@PathVariable("course-id") Integer courseId,
                                                                @RequestBody CourseRequest courseRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<Course>builder()
                .timestamp(LocalDateTime.now())
                .message("Update Course By ID Successfully")
                .status(HttpStatus.OK)
                .payload(courseService.updateCourseById(courseId, courseRequest))
                .build());
    }

    @Operation(summary = "Create a new Course")
    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody CourseRequest courseRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<Course>builder()
                .timestamp(LocalDateTime.now())
                .message("Create Course Successfully")
                .status(HttpStatus.OK)
                .payload(courseService.createCourse(courseRequest))
                .build());
    }

    @Operation(summary = "Delete course by ID")
    @DeleteMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Boolean>> deleteCourseById(@PathVariable("course-id") Integer courseId){
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<Boolean>builder()
                .timestamp(LocalDateTime.now())
                .message("Course deleted Successfully")
                .status(HttpStatus.OK)
                .payload(courseService.deleteCourseById(courseId))
                .build());
    }
}
