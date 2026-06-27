package com.example.student_library_management_system.service;

import com.example.student_library_management_system.model.Card;
import com.example.student_library_management_system.model.Student;
import com.example.student_library_management_system.repository.StudentRepository;
import com.example.student_library_management_system.requestdto.StudentRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;

    public String saveStudent(StudentRequestDto studentRequestDto){
        // convert the request dto into model class

        Student student = new Student();
        student.setName(studentRequestDto.getName());
        student.setDob(studentRequestDto.getDob());
        student.setAddress(studentRequestDto.getAddress());
        student.setMobile(studentRequestDto.getMobile());
        student.setEmail(studentRequestDto.getEmail());
        student.setSem(studentRequestDto.getSem());
        student.setDept(studentRequestDto.getDept());
        student.setGender(studentRequestDto.getGender());

        // whenever student adds, card also gets added as part of cascading
        Card card = new Card();
        card.setCardStatus("Active");
        card.setExpiryDate(LocalDate.now().plusYears(3).toString());
        card.setStudent(student);

        student.setCard(card);


        studentRepository.save(student);
        return "Student saved successfully!";
    }

    public Student getStudentById(int id){
        Optional<Student> studentOptional = studentRepository.findById(id);
        if(studentOptional.isPresent()){
            return studentOptional.get();
        } else {
            throw new RuntimeException("Student with id : "+id+" is not present");
        }
    }

    public List<Student> getAllStudents(){
        List<Student> studentList = studentRepository.findAll();
        return studentList;
    }

    public String deleteStudentById(int id){
        Student existingStudent = getStudentById(id);
        if(existingStudent!=null){
            studentRepository.deleteById(id);
            return "Student with id : "+id+" got deleted successfully!";
        } else {
            throw new RuntimeException("Student not found, hence cannot do delete");
        }
    }

    public String updateStudent(int id, StudentRequestDto newStudentRequestDto){
        Student existingStudent = getStudentById(id);
        if(existingStudent!=null){

            existingStudent.setName(newStudentRequestDto.getName());
            existingStudent.setDept(newStudentRequestDto.getDept());
            existingStudent.setSem(newStudentRequestDto.getSem());
            existingStudent.setDob(newStudentRequestDto.getDob());
            existingStudent.setEmail(newStudentRequestDto.getEmail());
            existingStudent.setMobile(newStudentRequestDto.getMobile());
            existingStudent.setGender(newStudentRequestDto.getGender());
            existingStudent.setAddress(newStudentRequestDto.getAddress());

            studentRepository.save(existingStudent);

            return "Student with id : "+id+" got updates successfully!";
        } else {
            throw new RuntimeException("Student not found, hence cannot do update");
        }
    }
}
