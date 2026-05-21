package com.example.session7_ex4.service;

import com.example.session7_ex4.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class LearningResourceService {

    private static final Map<Long, String> MOCK_RESOURCES = Map.of(
            1L, "Java Core",
            2L, "Spring Boot",
            3L, "Spring AOP"
    );

    public String findTitleById(Long id) {
        String title = MOCK_RESOURCES.get(id);
        if (title == null) {
            throw new ResourceNotFoundException("Learning resource with id " + id + " was not found.");
        }
        return title;
    }
}
