package com.rudra.Cms;

import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin(origins = "*")
public class StudentController {
    @Autowired
    StudentService service;

    @PostMapping("/ss")
    public String ss(@RequestBody Student s) {
        return service.ss(
                s.getRno(),
                s.getSname(),
                s.getDid());
    }

    @GetMapping("/gs")
    public List<Student> gs() {
        return service.gs();
    }

    @DeleteMapping("/ds/{rno}")
    public String ds(@PathVariable Integer rno) {
        return service.ds(rno);
    }

    @PutMapping("/us")
    public String us(@RequestBody Student s) {
        return service.us(
                s.getRno(),
                s.getSname(),
                s.getDid());
    }
}