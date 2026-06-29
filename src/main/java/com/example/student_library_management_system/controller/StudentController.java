package com.example.student_library_management_system.controller;


import com.example.student_library_management_system.model.Student;
import com.example.student_library_management_system.requestdto.StudentRequestDto;
import com.example.student_library_management_system.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student/apis")
public class StudentController {

    @Autowired
    StudentService studentService;

    //standard way for returning response - ResponseEntity (it contains http status code and body)
    @PostMapping("/save")
    public ResponseEntity<?> saveStudent(@RequestBody StudentRequestDto studentRequestDto){
        try{
            String response = studentService.saveStudent(studentRequestDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage()+"---"+e.getClass()+"--"+" Save operation failed");
        }
    }

    @GetMapping("/findById/{id}")
    public ResponseEntity<?> findStudentById(@PathVariable int id){
        try{
            Student student = studentService.getStudentById(id);
            return ResponseEntity.status(HttpStatus.OK).body(student);
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage()+"---"+e.getClass());
        }
    }

    @GetMapping("/findAll")
    public ResponseEntity<?> findAllStudents(){
        try{
            List<Student> studentList = studentService.getAllStudents();
            return ResponseEntity.status(HttpStatus.OK).body(studentList);
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage()+"---"+e.getClass());
        }
    }

    @GetMapping("/findByPage")
    public ResponseEntity<?> findStudentsByPage(@RequestParam int pageNo, @RequestParam int pageSize){
        try{
            Page<Student> studentList = studentService.findStudentsByPage(pageNo, pageSize);
            return ResponseEntity.status(HttpStatus.OK).body(studentList);
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage()+"---"+e.getClass());
        }
    }

    @GetMapping("/sort")
    public ResponseEntity<?> sortStudentsByField(@RequestParam String sortBy, @RequestParam String orderBy){
        try{
            List<Student> studentList = studentService.sortStudentsByField(sortBy, orderBy);
            return ResponseEntity.status(HttpStatus.OK).body(studentList);
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage()+"---"+e.getClass());
        }
    }

    @GetMapping("/findByPageAndSort")
    public ResponseEntity<?> findStudentsByFieldAndSort(@RequestParam int pageNo, @RequestParam int pageSize, @RequestParam String sortBy, @RequestParam String orderBy){
        try{
            Page<Student> studentList = studentService.findStudentsByPageAndSort(pageNo, pageSize,sortBy, orderBy);
            return ResponseEntity.status(HttpStatus.OK).body(studentList);
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage()+"---"+e.getClass());
        }
    }

    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<?> deleteStudentById(@PathVariable int id){
        try{
            String response = studentService.deleteStudentById(id);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage()+"---"+e.getClass());
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable int id, @RequestBody StudentRequestDto studentRequestDto){
        try{
            String response = studentService.updateStudent(id, studentRequestDto);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage()+"---"+e.getClass());
        }
    }

    @GetMapping("/findByEmail")
    public ResponseEntity<?> findStudentByEmail(@RequestParam String email){
        try{
            Student student = studentService.getStudentByEmail(email);
            return ResponseEntity.status(HttpStatus.OK).body(student);
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage()+"---"+e.getClass());
        }
    }

    @GetMapping("/findByDept")
    public ResponseEntity<?> findAllStudents(@RequestParam String dept){
        try{
            List<Student> studentList = studentService.getStudentByDept(dept);
            return ResponseEntity.status(HttpStatus.OK).body(studentList);
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage()+"---"+e.getClass());
        }
    }
}
