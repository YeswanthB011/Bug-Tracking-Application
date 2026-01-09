package com.bugtracker.dto;

import java.time.LocalDateTime;

public class UserStoryDTO {
    private Long id;
    private String title;
    private String description;
    private Integer storyPoints;
    private String status;
    private Long projectId;
    private String projectName;
    private Long assignedToId;
    private String assignedToName;
    private LocalDateTime createdDate;

    public UserStoryDTO() {
    }

    public UserStoryDTO(Long id, String title, String description, Integer storyPoints, String status,
                       Long projectId, String projectName, Long assignedToId, String assignedToName,
                       LocalDateTime createdDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.storyPoints = storyPoints;
        this.status = status;
        this.projectId = projectId;
        this.projectName = projectName;
        this.assignedToId = assignedToId;
        this.assignedToName = assignedToName;
        this.createdDate = createdDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getStoryPoints() {
        return storyPoints;
    }

    public void setStoryPoints(Integer storyPoints) {
        this.storyPoints = storyPoints;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Long getAssignedToId() {
        return assignedToId;
    }

    public void setAssignedToId(Long assignedToId) {
        this.assignedToId = assignedToId;
    }

    public String getAssignedToName() {
        return assignedToName;
    }

    public void setAssignedToName(String assignedToName) {
        this.assignedToName = assignedToName;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
}
