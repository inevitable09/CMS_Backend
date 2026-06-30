package com.rudra.Cms;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StudentService {
    @Autowired
    StudentDAO dao;

    public String ss(Integer rno, String sname, Integer did) {
        try {
            Student s = new Student(rno, sname, did);
            dao.ss(s);
            return "student created";
        } catch (Exception e) {
            return "Error adding student: " + e.getMessage();
        }
    }

    public List<Student> gs() {
        return dao.gs();
    }

    public String ds(Integer rno) {
        try {
            dao.ds(rno);
            return "student deleted";
        } catch (Exception e) {
            return "Error deleting student: " + e.getMessage();
        }
    }

    public String us(Integer rno, String sname, Integer did) {
        try {
            Student d = dao.find(rno);
            d.setSname(sname);
            d.setDid(did);
            dao.us(d);
            return "record updated";
        } catch (Exception e) {
            return "Error updating student: " + e.getMessage();
        }
    }

}
