package com.rudra.Cms;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@CrossOrigin(origins = "*")
public class DeptController {
    @Autowired
    DeptService service;

    @PostMapping("/sd")
    public String sd(@RequestBody Dept d) {
        return service.sd(d.getDid(), d.getDname());
    }

    @GetMapping("/gd")
    public List<Dept> gd() {
        return service.gd();
    }

    @DeleteMapping("/dd/{did}")
    public String dd(@PathVariable Integer did) {
        return service.dd(did);
    }

    @PutMapping("/ud")
    public String ud(@RequestBody Dept d) {
        return service.ud(d.getDid(), d.getDname());
    }
}
