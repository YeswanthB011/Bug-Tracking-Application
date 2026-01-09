package com.bugtracker.repository;

import com.bugtracker.model.UserStory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserStoryRepository extends JpaRepository<UserStory, Long> {
    List<UserStory> findByProject_Id(Long projectId);
    List<UserStory> findByAssignedTo_Id(Long userId);
}
