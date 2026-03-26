package org.example.tester.controller;

import org.example.tester.model.Test;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @PostMapping("/get")
    public double add(@RequestBody Test req){
        return req.getNum1() + req.getNum2();
    }
    @PostMapping("/sub")
    public double sub(@RequestBody Test req){
        return req.getNum1() - req.getNum2();
    }
    @PostMapping("/mul")
    public double mul(@RequestBody Test req){
        return req.getNum1() - req.getNum2();
    }
    @PostMapping("/davtools")
    public double dev(@RequestBody Test req){
        return  req.getNum1() / req.getNum2();
    }
}
