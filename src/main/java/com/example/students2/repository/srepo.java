package com.example.students2.repository;

import com.example.students2.entity.SEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface srepo extends JpaRepository<SEntity,Integer> {
}
