package com.example.StudentRestAPI.Service;

import com.example.StudentRestAPI.DTO.AddStudentDTO;
import com.example.StudentRestAPI.DTO.StudentDTO;
import com.example.StudentRestAPI.Entity.Student;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface StudentServiceInterface {
        List<StudentDTO> getAllStudent();

        List<StudentDTO> getStudentByName(String name);

        StudentDTO getStudentByID(Long id);

        StudentDTO createNewStudent(AddStudentDTO addStudentDTO);

        void deleteStudentById(Long id);

        StudentDTO updateStudent(AddStudentDTO addStudentDTO , Long id);


        StudentDTO updatePartialStudent(Map<String, Object> updates, Long id);
}
