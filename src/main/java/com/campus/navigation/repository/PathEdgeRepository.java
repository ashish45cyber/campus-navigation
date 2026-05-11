package com.campus.navigation.repository;

import com.campus.navigation.model.PathEdge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PathEdgeRepository extends JpaRepository<PathEdge, Long> {
}
