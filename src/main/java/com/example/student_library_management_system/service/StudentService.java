package com.example.student_library_management_system.service;

import com.example.student_library_management_system.model.Card;
import com.example.student_library_management_system.model.Student;
import com.example.student_library_management_system.repository.StudentRepository;
import com.example.student_library_management_system.requestdto.StudentRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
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

    /*
    Pagination - fetching or getting the records or data in the form of pages
    pagenumber - the number of page we want to see(0,1,2,3,4,5...)
    pagesize - total number of records in each page(fixed for each page)

    total number of record - 28, page size - 5
    0th page - 1-5
    1st page - 6-10
    2nd page - 11-15
    3rd page - 16-20
    4th page - 21-25
    5th page - 26-28

    total numbers of records-11, page size-3
    0th page - 1-3
    1st page - 4-6
    2nd page - 7-9
    3rd page - 10-11

     */
    public Page<Student> findStudentsByPage(int pageNo, int pageSize){
        Page<Student> studentList = studentRepository.findAll(PageRequest.of(pageNo, pageSize));
        return studentList;
    }

    // sorting - arranging the records based on ascending or descending order of some fields
    public List<Student> sortStudentsByField(String sortBy, String orderBy){
        List<Student> studentList = null;
        if(orderBy.equalsIgnoreCase("ascending")){
            studentList = studentRepository.findAll(Sort.by(sortBy).ascending());
        } else if(orderBy.equalsIgnoreCase("descending")){
            studentList = studentRepository.findAll(Sort.by(sortBy).descending());
        }
        return studentList;
    }

    // pagination and sorting
    public Page<Student> findStudentsByPageAndSort(int pageNo, int pageSize, String sortBy, String orderBy){
        Page<Student> studentList = null;
        if(orderBy.equalsIgnoreCase("ascending")){
            studentList = studentRepository.findAll(PageRequest.of(pageNo, pageSize, Sort.by(sortBy).ascending()));
        } else if(orderBy.equalsIgnoreCase("descending")){
            studentList = studentRepository.findAll(PageRequest.of(pageNo, pageSize, Sort.by(sortBy).descending()));
        }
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

    public Student getStudentByEmail(String email){
        Student student = studentRepository.getStudentByEmail(email);
        return student;
    }

    public List<Student> getStudentByDept(String dept){
        List<Student> studentList = studentRepository.getStudentByDept(dept);
        return studentList;
    }
}
