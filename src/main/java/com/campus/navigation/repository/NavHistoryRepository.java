package com.campus.navigation.repository;

import com.campus.navigation.model.NavHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NavHistoryRepository extends JpaRepository<NavHistory, Long> {
    List<NavHistory> findAllByOrderByTimestampDesc();
}
