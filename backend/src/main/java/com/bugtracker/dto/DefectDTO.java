package com.bugtracker.dto;

import java.time.LocalDateTime;

public class DefectDTO {
    private Long id;
    private String title;
    private String description;
    private String severity;
    private String status;
    private Long userStoryId;
    private String userStoryTitle;
    private Long reportedById;
    private String reportedByName;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;

    public DefectDTO() {
    }

    public DefectDTO(Long id, String title, String description, String severity, String status,
                    Long userStoryId, String userStoryTitle, Long reportedById, String reportedByName,
                    LocalDateTime createdDate, LocalDateTime updatedDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.severity = severity;
        this.status = status;
        this.userStoryId = userStoryId;
        this.userStoryTitle = userStoryTitle;
        this.reportedById = reportedById;
        this.reportedByName = reportedByName;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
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

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getUserStoryId() {
        return userStoryId;
    }

    public void setUserStoryId(Long userStoryId) {
        this.userStoryId = userStoryId;
    }

    public String getUserStoryTitle() {
        return userStoryTitle;
    }

    public void setUserStoryTitle(String userStoryTitle) {
        this.userStoryTitle = userStoryTitle;
    }

    public Long getReportedById() {
        return reportedById;
    }

    public void setReportedById(Long reportedById) {
        this.reportedById = reportedById;
    }

    public String getReportedByName() {
        return reportedByName;
    }

    public void setReportedByName(String reportedByName) {
        this.reportedByName = reportedByName;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }
}
