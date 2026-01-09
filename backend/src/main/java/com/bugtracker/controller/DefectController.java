package com.bugtracker.controller;

import com.bugtracker.dto.DefectDTO;
import com.bugtracker.model.User;
import com.bugtracker.repository.UserRepository;
import com.bugtracker.service.DefectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/defects")
@CrossOrigin(origins = "http://localhost:4200")
public class DefectController {

    @Autowired
    private DefectService defectService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<DefectDTO>> getAllDefects() {
        return ResponseEntity.ok(defectService.getAllDefects());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DefectDTO> getDefectById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(defectService.getDefectById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/user-story/{userStoryId}")
    public ResponseEntity<List<DefectDTO>> getDefectsByUserStory(@PathVariable Long userStoryId) {
        return ResponseEntity.ok(defectService.getDefectsByUserStory(userStoryId));
    }

    @PostMapping
    public ResponseEntity<DefectDTO> createDefect(@RequestBody DefectDTO defectDTO) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            defectDTO.setReportedById(user.getId());
            DefectDTO created = defectService.createDefect(defectDTO);
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<DefectDTO> updateDefect(@PathVariable Long id, @RequestBody DefectDTO defectDTO) {
        try {
            DefectDTO updated = defectService.updateDefect(id, defectDTO);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<DefectDTO> updateDefectStatus(@PathVariable Long id, @RequestBody Map<String, String> request) {
        try {
            String status = request.get("status");
            DefectDTO updated = defectService.updateDefectStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

}
