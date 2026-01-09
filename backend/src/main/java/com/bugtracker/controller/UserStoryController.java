package com.bugtracker.controller;

import com.bugtracker.dto.UserStoryDTO;
import com.bugtracker.service.UserStoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user-stories")
@CrossOrigin(origins = "http://localhost:4200")
public class UserStoryController {

    @Autowired
    private UserStoryService userStoryService;

    @GetMapping
    public ResponseEntity<List<UserStoryDTO>> getAllUserStories() {
        return ResponseEntity.ok(userStoryService.getAllUserStories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserStoryDTO> getUserStoryById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(userStoryService.getUserStoryById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<UserStoryDTO>> getUserStoriesByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(userStoryService.getUserStoriesByProject(projectId));
    }

    @PostMapping
    public ResponseEntity<UserStoryDTO> createUserStory(@RequestBody UserStoryDTO userStoryDTO) {
        try {
            UserStoryDTO created = userStoryService.createUserStory(userStoryDTO);
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/assign")
    public ResponseEntity<UserStoryDTO> assignUserStory(@PathVariable Long id, @RequestBody Map<String, Long> request) {
        try {
            Long userId = request.get("userId");
            UserStoryDTO updated = userStoryService.assignUserStory(id, userId);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<UserStoryDTO> updateUserStoryStatus(@PathVariable Long id, @RequestBody Map<String, String> request) {
        try {
            String status = request.get("status");
            UserStoryDTO updated = userStoryService.updateUserStoryStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
