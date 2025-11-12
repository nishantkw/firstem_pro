package com.crud.Project.studentcontrollers;

import com.crud.Project.Model.student;
import com.crud.Project.studentrepo.studentrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class studentcontrollers {
    @Autowired
    studentrepo repo;
    @GetMapping("/student")
    public List<student>getAllStudents(){
        List<student> list=repo.findAll();
        return list;
    }
    @GetMapping("/student/{id}")
    public student getStudentById(@PathVariable int id){
        student student=repo.findById(id).get();
        return student;
    }
    @PostMapping("/create")
    public void createstudent(@RequestBody student student){
        repo.save(student);
    }
    @DeleteMapping("/delete/{id}")
    public void deletestudent(@PathVariable int id){
        student student=repo.findById(id).get();
        repo.delete(student);
    }
}
