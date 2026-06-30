package com.rudra.Cms;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Repository;
import java.util.*;
import org.springframework.jdbc.core.*;

@Repository
public class StudentDAO {
    @Autowired
    JdbcTemplate jt;

    public int ss(Student d) {
        String sql = "insert into student values(?, ?, ?)";
        return jt.update(sql, d.getRno(), d.getSname(), d.getDid());
    }

    public List<Student> gs() {
        String sql = "select s.rno, s.sname, s.did, d.dname from student s, dept d where s.did=d.did";
        return jt.query(sql, new BeanPropertyRowMapper<>(Student.class));
    }

    public int ds(Integer rno) {
        String sql = "delete from student where rno=?";
        return jt.update(sql, rno);
    }

    public int us(Student d) {
        String sql = "update student set sname=?, did=? where rno=?";
        return jt.update(sql, d.getSname(), d.getDid(), d.getRno());
    }

    public Student find(Integer rno) {
        String sql = "select * from student where rno=?";
        return jt.queryForObject(sql, new BeanPropertyRowMapper<>(Student.class), rno);
    }
}
