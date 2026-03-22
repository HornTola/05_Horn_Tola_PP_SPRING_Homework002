package org.example._5horntolaspringhomework002.service;

import org.example._5horntolaspringhomework002.model.Instructor;
import org.example._5horntolaspringhomework002.model.request.InstructorRequest;

import java.util.List;

public interface InstructorService {

    List<Instructor> getAllInstructor();

    Instructor getInstructorById(Integer instructorId);

    Instructor createInstructor(InstructorRequest instructorRequest);

    Instructor updateInstructorById(Integer instructorId, InstructorRequest instructorRequest);

    Instructor deleteInstructorById(Integer instructorId);
}
