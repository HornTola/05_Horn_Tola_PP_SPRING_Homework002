package org.example._5horntolaspringhomework002.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Options;
import org.example._5horntolaspringhomework002.model.Course;
import org.example._5horntolaspringhomework002.model.Instructor;
import org.example._5horntolaspringhomework002.model.Student;
import org.example._5horntolaspringhomework002.model.request.StudentRequest;
import org.example._5horntolaspringhomework002.model.response.ApiResponse;
import org.example._5horntolaspringhomework002.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @Operation(summary = "Get all students")
    @GetMapping
    public List<Student> getAllStudent(){
        return studentService.getAllStudent();
    }

    @Operation(summary = "Get student by ID")
    @GetMapping("/{studentId}")
    public ResponseEntity<ApiResponse<Student>> getStudentById(@PathVariable Integer studentId){

        if (studentService.getStudentById(studentId) != null) {
            ApiResponse response = ApiResponse.builder()
                    .timestamp(LocalDateTime.now())
                    .message("Get Student By ID " + studentId + " Successfully")
                    .status(HttpStatus.OK)
                    .payload(studentService.getStudentById(studentId))
                    .build();

            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Update student by ID")
    @PutMapping("/{studentId}")
    public ResponseEntity<ApiResponse<Student>> updateStudentById(
            @PathVariable Long studentId,
            @RequestBody StudentRequest studentRequest) {

        Student updated = studentService.updateStudentById(studentId, studentRequest);

        return ResponseEntity.ok(ApiResponse.<Student>builder()
                .timestamp(LocalDateTime.now())
                .message("Update Student By ID Successfully")
                .status(HttpStatus.OK)
                .payload(updated)
                .build());
    }

    @Operation(summary = "Create new student")
    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(@RequestBody StudentRequest studentRequest){

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<Student>builder()
                .timestamp(LocalDateTime.now())
                .message("Create Student Successfully")
                .status(HttpStatus.OK)
                .payload(studentService.createStudent(studentRequest))
                .build());
    }

    @Operation(summary = "Delete student by ID")
    @DeleteMapping("/{studentId}")
    public ResponseEntity<ApiResponse<Void>> deleteStudentById(@PathVariable Integer studentId) {
        studentService.deleteStudentById(studentId);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .message("Delete Student Successfully")
                .status(HttpStatus.OK)
                .build());
    }
}
