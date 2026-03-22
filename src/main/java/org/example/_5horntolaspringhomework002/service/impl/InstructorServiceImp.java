package org.example._5horntolaspringhomework002.service.impl;

import org.example._5horntolaspringhomework002.model.Instructor;
import org.example._5horntolaspringhomework002.model.request.InstructorRequest;
import org.example._5horntolaspringhomework002.repository.InstructorRepository;
import org.example._5horntolaspringhomework002.service.InstructorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorServiceImp implements InstructorService {

    private final InstructorRepository instructorRepository;

    public InstructorServiceImp(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    @Override
    public List<Instructor> getAllInstructor() {
        return instructorRepository.getAllInstructor();
    }

    @Override
    public Instructor getInstructorById(Integer instructorId) {
        return instructorRepository.findInstructorById(instructorId);
    }

    @Override
    public Instructor createInstructor(InstructorRequest instructorRequest) {
        return instructorRepository.saveInstructor(instructorRequest);
    }

    @Override
    public Instructor updateInstructorById(Integer instructorId, InstructorRequest instructorRequest) {
        return instructorRepository.updateInstructorById(instructorId, instructorRequest);
    }

    @Override
    public Instructor deleteInstructorById(Integer instructorId) {
        instructorRepository.deleteInstructorById(instructorId);
        return null;
    }
}
