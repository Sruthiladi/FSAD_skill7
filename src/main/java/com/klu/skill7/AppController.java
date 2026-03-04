package com.klu.skill7;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class AppController {

    @Autowired
    private ServiceLayer service;

    @PostMapping
    public ResponseEntity<Course> addCourse(@RequestBody Course c){
        return new ResponseEntity<>(service.addCourse(c),HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAll(){
        return new ResponseEntity<>(service.getAllCourses(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourse(@PathVariable int id){

        Optional<Course> c = service.getCourse(id);

        if(c.isPresent())
            return new ResponseEntity<>(c.get(),HttpStatus.OK);
        else
            return new ResponseEntity<>("Course Not Found",HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id,@RequestBody Course c){

        Optional<Course> existing = service.getCourse(id);

        if(existing.isPresent()){
            c.setCourseId(id);
            return new ResponseEntity<>(service.updateCourse(c),HttpStatus.OK);
        }

        return new ResponseEntity<>("Course Not Found",HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id){

        Optional<Course> c = service.getCourse(id);

        if(c.isPresent()){
            service.deleteCourse(id);
            return new ResponseEntity<>("Course Deleted",HttpStatus.OK);
        }

        return new ResponseEntity<>("Course Not Found",HttpStatus.NOT_FOUND);
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<List<Course>> search(@PathVariable String title){
        return new ResponseEntity<>(service.searchByTitle(title),HttpStatus.OK);
    }

}