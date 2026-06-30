package com.rudra.Cms;

public class Student {
    private Integer rno;
    private String sname;
    private Integer did;
    private String dname;

    public Student() {}

    public Student(Integer rno, String sname, Integer did) {
        this.rno = rno;
        this.sname = sname;
        this.did = did;
    }

    public Student(Integer rno, String sname, Integer did, String dname) {
        this.rno = rno;
        this.sname = sname;
        this.did = did;
        this.dname = dname;
    }

    // Getters and Setters
    public Integer getRno() {
        return rno;
    }

    public void setRno(Integer rno) {
        this.rno = rno;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public Integer getDid() {
        return did;
    }

    public void setDid(Integer did) {
        this.did = did;
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

}