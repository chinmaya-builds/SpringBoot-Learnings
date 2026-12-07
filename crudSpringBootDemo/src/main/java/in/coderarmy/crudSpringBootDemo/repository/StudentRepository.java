package in.coderarmy.crudSpringBootDemo.repository;

import in.coderarmy.crudSpringBootDemo.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentRepository {
    public Student saveStudent(Student studentReq){
    //save to db
        System.out.println("Inside Student Repository");
        System.out.println("Exit Student Repository");
        Student s1 = new Student();
        s1.setName("Aditya");
        s1.setAge(28);
        s1.setEmail("aditya@gmail.com");
        s1.setRollNo(101);
        s1.setSubject("Spring framework");
        return s1;
    }
}
