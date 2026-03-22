package org.example._5horntolaspringhomework002.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.example._5horntolaspringhomework002.model.Instructor;
import org.example._5horntolaspringhomework002.model.Student;
import org.example._5horntolaspringhomework002.model.request.InstructorRequest;
import org.example._5horntolaspringhomework002.model.response.ApiResponse;
import org.example._5horntolaspringhomework002.service.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/instructors")
@RequiredArgsConstructor
public class InstructorController {
    private final InstructorService instructorService;

    @Operation(summary = "Get all Instructor")
    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructor() {
        List<Instructor> instructors = instructorService.getAllInstructor();
        ApiResponse<List<Instructor>> response = new ApiResponse<>(
                LocalDateTime.now(),
                "Get Instructor Sucess",
                HttpStatus.OK,
                instructors
        );
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get Instructor by id")
    @GetMapping("/{instructorId}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable Integer instructorId) {

        if (instructorService.getInstructorById(instructorId) != null) {
            ApiResponse response = ApiResponse.builder()
                    .timestamp(LocalDateTime.now())
                    .message("Get Instructor By ID " + instructorId + " Successfully")
                    .status(HttpStatus.OK)
                    .payload(instructorService.getInstructorById(instructorId))
                    .build();

            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Create a new Instructor")
    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructorById(@RequestBody InstructorRequest instructorRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<Instructor>builder()
                        .timestamp(LocalDateTime.now())
                        .message("Create Instructor Successfully")
                        .status(HttpStatus.OK)
                .payload(instructorService.createInstructor(instructorRequest))
                .build());
    }

    @Operation(summary = "Update Instructor by id")
    @PutMapping("/{instructorId}")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructorById(@PathVariable Integer instructorId,
    @RequestBody InstructorRequest instructorRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<Instructor>builder()
                .timestamp(LocalDateTime.now())
                .message("Update Instructor By ID Successfully")
                .status(HttpStatus.OK)
                .payload(instructorService.updateInstructorById(instructorId, instructorRequest))
                .build());
    }

    @Operation(summary = "Delete Instructor by ID")
    @DeleteMapping("/{instructorId}")
    public ResponseEntity<ApiResponse<Void>> deleteInstructorById(@PathVariable Integer instructorId) {
        instructorService.deleteInstructorById(instructorId); // Now returns void, so no error!

        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .message("Delete Instructor By ID " + instructorId + " Successfully")
                .status(HttpStatus.OK)
                .build());
    }
}