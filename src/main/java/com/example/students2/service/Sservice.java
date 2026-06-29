package com.example.students2.service;

import com.example.students2.entity.SEntity;
import com.example.students2.repository.srepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class Sservice {
    //dependecy injection
    @Autowired
    private srepo repo;

    public SEntity toStoreData(SEntity s) {
        if (s.getAge() > 0) {
            return repo.save(s);
        }
        return null;

    }

    public List<SEntity> getAll()
    {
        return repo.findAll();
    }
}


