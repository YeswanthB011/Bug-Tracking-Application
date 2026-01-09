package com.bugtracker.service;

import com.bugtracker.dto.DefectDTO;
import com.bugtracker.model.Defect;
import com.bugtracker.model.User;
import com.bugtracker.model.UserStory;
import com.bugtracker.repository.DefectRepository;
import com.bugtracker.repository.UserRepository;
import com.bugtracker.repository.UserStoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DefectService {

    @Autowired
    private DefectRepository defectRepository;

    @Autowired
    private UserStoryRepository userStoryRepository;

    @Autowired
    private UserRepository userRepository;

    public List<DefectDTO> getAllDefects() {
        return defectRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public DefectDTO getDefectById(Long id) {
        Defect defect = defectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Defect not found"));
        return convertToDTO(defect);
    }

    public List<DefectDTO> getDefectsByUserStory(Long userStoryId) {
        return defectRepository.findByUserStory_Id(userStoryId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public DefectDTO createDefect(DefectDTO defectDTO) {
        UserStory userStory = userStoryRepository.findById(defectDTO.getUserStoryId())
                .orElseThrow(() -> new RuntimeException("User story not found"));

        User reportedBy = userRepository.findById(defectDTO.getReportedById())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Defect defect = new Defect();
        defect.setTitle(defectDTO.getTitle());
        defect.setDescription(defectDTO.getDescription());
        defect.setSeverity(Defect.DefectSeverity.valueOf(defectDTO.getSeverity()));
        defect.setUserStory(userStory);
        defect.setReportedBy(reportedBy);
        
        if (defectDTO.getStatus() != null) {
            defect.setStatus(Defect.DefectStatus.valueOf(defectDTO.getStatus()));
        }

        Defect savedDefect = defectRepository.save(defect);
        return convertToDTO(savedDefect);
    }

    public DefectDTO updateDefect(Long id, DefectDTO defectDTO) {
        Defect defect = defectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Defect not found"));

        defect.setTitle(defectDTO.getTitle());
        defect.setDescription(defectDTO.getDescription());
        defect.setSeverity(Defect.DefectSeverity.valueOf(defectDTO.getSeverity()));
        defect.setStatus(Defect.DefectStatus.valueOf(defectDTO.getStatus()));

        Defect savedDefect = defectRepository.save(defect);
        return convertToDTO(savedDefect);
    }

    public DefectDTO updateDefectStatus(Long id, String status) {
        Defect defect = defectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Defect not found"));

        defect.setStatus(Defect.DefectStatus.valueOf(status));
        Defect savedDefect = defectRepository.save(defect);
        return convertToDTO(savedDefect);
    }

    private DefectDTO convertToDTO(Defect defect) {
        DefectDTO dto = new DefectDTO();
        dto.setId(defect.getId());
        dto.setTitle(defect.getTitle());
        dto.setDescription(defect.getDescription());
        dto.setSeverity(defect.getSeverity().name());
        dto.setStatus(defect.getStatus().name());
        dto.setUserStoryId(defect.getUserStory().getId());
        dto.setUserStoryTitle(defect.getUserStory().getTitle());
        dto.setReportedById(defect.getReportedBy().getId());
        dto.setReportedByName(defect.getReportedBy().getName());
        dto.setCreatedDate(defect.getCreatedDate());
        dto.setUpdatedDate(defect.getUpdatedDate());
        return dto;
    }
}
