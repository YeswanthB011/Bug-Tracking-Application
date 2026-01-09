package com.bugtracker.repository;

import com.bugtracker.model.Defect;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DefectRepository extends JpaRepository<Defect, Long> {
    List<Defect> findByUserStory_Id(Long userStoryId);
    List<Defect> findByReportedBy_Id(Long userId);
}
