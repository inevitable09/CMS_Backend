package com.rudra.Cms;

import org.springframework.stereotype.Service;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class DeptService {
    @Autowired
    DeptDao dao;

    public String sd(Integer did, String dname) {
        try {
            Dept d = new Dept(did, dname);
            dao.sd(d);
            return "dept created";
        } catch (Exception e) {
            return "Create Error: " + e.getMessage();
        }
    }

    public List<Dept> gd() {
        return dao.gd();
    }

    public String dd(Integer did) {
        try {
            dao.dd(did);
            return "dept deleted";
        } catch (Exception e) {
            return "Delete Error: " + e.getMessage();
        }
    }

    public String ud(Integer did, String dname) {
        try {
            Dept d = dao.find(did);
            d.setDname(dname);
            dao.ud(d);
            return "record updated";
        } catch (Exception e) {
            return "Update Error: " + e.getMessage();
        }
    }

}
