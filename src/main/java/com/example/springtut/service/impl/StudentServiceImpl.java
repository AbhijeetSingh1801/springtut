package com.example.springtut.service.impl;

import com.example.springtut.dto.StudentDto;
import com.example.springtut.entity.Student;
import com.example.springtut.repository.StudentRepository;
import com.example.springtut.service.StudentService;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {


    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents(){
        List<Student> students = studentRepository.findAll();
        return students
                .stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .toList();
    }



    @Override
    public StudentDto getStudentById(Long id){
        Student student = studentRepository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("Student id not found"));
        return modelMapper.map(student, StudentDto.class);
    }
}
