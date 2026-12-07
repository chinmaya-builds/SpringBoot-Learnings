package in.coderarmy.crudSpringBootDemo.service;

import in.coderarmy.crudSpringBootDemo.entity.Student;
import in.coderarmy.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }
     public Student createStudent(Student studentReq){
           //business logic
         //store to db
         System.out.println("Inside Student Service");
         Student studentResp=studentRepository.saveStudent(studentReq);
         System.out.println("Exit Student Service");

         return studentResp;
     }
}
//1. End point listen (/app/students POST)

//2.Business logic

//3.Interact with DB to store

//4.Response back to client(postman)
