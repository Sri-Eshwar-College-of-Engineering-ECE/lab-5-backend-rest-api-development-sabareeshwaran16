package com.example.api.repository;

import com.example.api.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResourceRepository extends JpaRepository<Resource, Long> {
    List<Resource> findByOwnerId(Long ownerId);
}
