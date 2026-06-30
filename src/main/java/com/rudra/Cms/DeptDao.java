package com.rudra.Cms;

import org.springframework.stereotype.Repository;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.*;

@Repository
public class DeptDao {
    @Autowired
    JdbcTemplate jt;

    public int sd(Dept d) {
        String sql = "insert into dept values(?,?)";
        return jt.update(sql, d.getDid(), d.getDname());
    }

    public List<Dept> gd() {
        String sql = "select * from dept";
        return jt.query(sql, new BeanPropertyRowMapper<>(Dept.class));
    }

    public int dd(Integer did) {
        String sql = "delete from dept where did=?";
        return jt.update(sql, did);
    }

    public int ud(Dept d) {
        String sql = "update dept set dname=? where did=?";
        return jt.update(sql, d.getDname(), d.getDid());
    }

    public Dept find(Integer did) {
        String sql = "select * from dept where did=?";
        return jt.queryForObject(sql, new BeanPropertyRowMapper<>(Dept.class), did);
    }
}
