package com.bugtracker.service;

import com.bugtracker.dto.UserStoryDTO;
import com.bugtracker.model.Project;
import com.bugtracker.model.User;
import com.bugtracker.model.UserStory;
import com.bugtracker.repository.ProjectRepository;
import com.bugtracker.repository.UserRepository;
import com.bugtracker.repository.UserStoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserStoryService {

    @Autowired
    private UserStoryRepository userStoryRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    public List<UserStoryDTO> getAllUserStories() {
        return userStoryRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public UserStoryDTO getUserStoryById(Long id) {
        UserStory userStory = userStoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User story not found"));
        return convertToDTO(userStory);
    }

    public List<UserStoryDTO> getUserStoriesByProject(Long projectId) {
        return userStoryRepository.findByProject_Id(projectId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public UserStoryDTO createUserStory(UserStoryDTO userStoryDTO) {
        Project project = projectRepository.findById(userStoryDTO.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        UserStory userStory = new UserStory();
        userStory.setTitle(userStoryDTO.getTitle());
        userStory.setDescription(userStoryDTO.getDescription());
        userStory.setStoryPoints(userStoryDTO.getStoryPoints());
        userStory.setProject(project);
        
        if (userStoryDTO.getStatus() != null) {
            userStory.setStatus(UserStory.UserStoryStatus.valueOf(userStoryDTO.getStatus()));
        }

        UserStory savedStory = userStoryRepository.save(userStory);
        return convertToDTO(savedStory);
    }

    public UserStoryDTO assignUserStory(Long userStoryId, Long userId) {
        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new RuntimeException("User story not found"));

        User user = null;
        if (userId != null) {
            user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
        }

        userStory.setAssignedTo(user);
        UserStory savedStory = userStoryRepository.save(userStory);
        return convertToDTO(savedStory);
    }

    public UserStoryDTO updateUserStoryStatus(Long userStoryId, String status) {
        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new RuntimeException("User story not found"));

        userStory.setStatus(UserStory.UserStoryStatus.valueOf(status));
        UserStory savedStory = userStoryRepository.save(userStory);
        return convertToDTO(savedStory);
    }

    private UserStoryDTO convertToDTO(UserStory userStory) {
        UserStoryDTO dto = new UserStoryDTO();
        dto.setId(userStory.getId());
        dto.setTitle(userStory.getTitle());
        dto.setDescription(userStory.getDescription());
        dto.setStoryPoints(userStory.getStoryPoints());
        dto.setStatus(userStory.getStatus().name());
        dto.setProjectId(userStory.getProject().getId());
        dto.setProjectName(userStory.getProject().getName());
        dto.setCreatedDate(userStory.getCreatedDate());
        
        if (userStory.getAssignedTo() != null) {
            dto.setAssignedToId(userStory.getAssignedTo().getId());
            dto.setAssignedToName(userStory.getAssignedTo().getName());
        }
        
        return dto;
    }
}
