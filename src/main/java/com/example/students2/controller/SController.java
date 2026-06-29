package com.example.students2.controller;

import com.example.students2.entity.SEntity;
import com.example.students2.service.Sservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
public class SController {

    @Autowired
    private Sservice ser;

    @PostMapping("/add")
    public SEntity add(@RequestBody SEntity s)
    {
       return ser.toStoreData(s);
    }
   @GetMapping("/getAll")
    public List<SEntity> getAll(SEntity s)
    {
        return ser.getAll();
    }
}
