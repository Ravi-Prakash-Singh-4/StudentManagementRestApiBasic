package com.example.StudentRestAPI.Controller;

import com.example.StudentRestAPI.DTO.AddStudentDTO;
import com.example.StudentRestAPI.DTO.StudentDTO;
import com.example.StudentRestAPI.Service.StudentServiceInterface;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@AllArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentServiceInterface studentServiceInterface;

    @GetMapping
    public ResponseEntity<List<StudentDTO>> getStudent(){
        return ResponseEntity.ok().body(studentServiceInterface.getAllStudent());
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<StudentDTO>> getStudentByName(@PathVariable(name = "name") String studentName){
        return ResponseEntity.ok().body(studentServiceInterface.getStudentByName(studentName));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<StudentDTO> getStudentByID(@PathVariable(name = "id") Long id){
        return ResponseEntity.ok().body(studentServiceInterface.getStudentByID(id));
    }

    @PostMapping("/create")
    public ResponseEntity<StudentDTO> createNewStudent(@RequestBody @Valid AddStudentDTO addStudentDTO){
         return  ResponseEntity.status(HttpStatus.CREATED).body(studentServiceInterface.createNewStudent(addStudentDTO));
    }


    @PutMapping("/update/{id}")
    public  ResponseEntity<StudentDTO> updateStudent(@RequestBody AddStudentDTO addStudentDTO , @PathVariable Long id){
        return  ResponseEntity.ok(studentServiceInterface.updateStudent(addStudentDTO , id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentServiceInterface.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("update-partial/{id}")
    public  ResponseEntity<StudentDTO> updatePartialStudent(@RequestBody Map<String, Object> updates, @PathVariable Long id){
        return  ResponseEntity.ok(studentServiceInterface.updatePartialStudent(updates , id));
    }
}
