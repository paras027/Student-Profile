package com.example.basicproject.BasicProject.controller;


import DTO.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api")
public class DataController {

    ArrayList<Student> list = new ArrayList();

    @PostMapping("/addData")
    public ResponseEntity addData(@RequestBody Student student) {
        for(Student studentdata: list){
            if(studentdata == student){
                return ResponseEntity.status(HttpStatus.OK).body("Already Exists");
            }
        }
        list.add(student);
        return ResponseEntity.status(HttpStatus.OK).body("Added successfully");
    }
    @GetMapping("/getDatabyId/{id}")
    public ResponseEntity<Student> getDatabyId(@PathVariable int id) {
        for(Student studentdata: list){
            if(studentdata.getId() == id){
                return ResponseEntity.ok(studentdata);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }
    @GetMapping("/getData")
    public ArrayList<Student> getData(){
        return list;
    }

    @DeleteMapping("/deleteData")
    public ResponseEntity deleteDate(@RequestBody Student student){
        boolean remove = list.removeIf(s->s.getId() == student.getId());
        if(remove){
            return ResponseEntity.status(HttpStatus.OK).body("Deleted successfully");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found");
    }

    @PutMapping("/updateData")
    public ResponseEntity updateData(@RequestBody Student student){
        for(Student studentdata: list){
            if(studentdata.getId() == student.getId()){
                studentdata.setName(student.getName());
                studentdata.setAge(student.getAge());
                return ResponseEntity.status(HttpStatus.OK).body("Updated successfully");
            }
        }
        return ResponseEntity.status(HttpStatus.OK).body("Not Found");
    }
}
