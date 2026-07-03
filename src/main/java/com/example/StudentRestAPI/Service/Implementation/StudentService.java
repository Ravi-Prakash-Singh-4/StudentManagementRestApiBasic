package com.example.StudentRestAPI.Service.Implementation;

import com.example.StudentRestAPI.DTO.AddStudentDTO;
import com.example.StudentRestAPI.DTO.StudentDTO;
import com.example.StudentRestAPI.Entity.Student;
import com.example.StudentRestAPI.Repository.StudentRepository;
import com.example.StudentRestAPI.Service.StudentServiceInterface;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;



@Service
@RequiredArgsConstructor
public class StudentService implements StudentServiceInterface {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDTO> getAllStudent(){

        List<Student> students = studentRepository.findAll();

        return students
                .stream()
                .map(student -> new StudentDTO(student.getId() , student.getName() , student.getFatherName() , student.getAge() , student.getEmail() , student.getAddress()))
                .toList();
    }

    @Override
    public List<StudentDTO> getStudentByName(String name) {

        List<Student> students = studentRepository.findByName(name);

        return students
                .stream()
                .map(student -> new StudentDTO(student.getId() , student.getName() , student.getFatherName() , student.getAge() , student.getEmail() , student.getAddress()))
                .toList();

        // above can also write as : return students.stream().map(student -> modelMapper.map(students , StudentDTO.class)).toList();
    }
    @Override
    public StudentDTO getStudentByID(Long id) {

        Student student = studentRepository.findById(id).orElseThrow( ()-> new IllegalArgumentException("No student exist with id :" + id));
        return modelMapper.map(student , StudentDTO.class);
    }

    @Override
    public StudentDTO createNewStudent(AddStudentDTO addStudentDTO) {

        Student newStudent = modelMapper.map(addStudentDTO , Student.class);
        Student student = studentRepository.save(newStudent);
        return  modelMapper.map(student , StudentDTO.class);
    }

    @Override
    public void deleteStudentById(Long id) {

        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student Not Present with Id : " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDTO updateStudent(AddStudentDTO addStudentDTO, Long id) {

      Student student = studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("No student Exist with id: "+ id));
      modelMapper.map(addStudentDTO,student);
      student = studentRepository.save(student);

      return  modelMapper.map(student , StudentDTO.class);
    }

    @Override
    public StudentDTO updatePartialStudent(Map<String, Object> updates , Long id) {

        Student student = studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("No student Exist with id: "+ id));

        updates.forEach((field, value)->{
            switch (field){
                case "name":
                    student.setName((String)value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                case "age":
                    student.setAge((int) value);
                    break;
                case "fatherName":
                    student.setFatherName((String) value);
                    break;
                case "address":
                    student.setAddress((String) value);
                    break;
                default: throw new IllegalArgumentException("Field Not Support");
            }
        });

        Student updatedStudent = studentRepository.save(student);

        return modelMapper.map(updatedStudent,StudentDTO.class);
    }

}
