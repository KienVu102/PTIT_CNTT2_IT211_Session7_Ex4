package com.example.session7_ex4.controller;

import com.example.session7_ex4.service.LearningResourceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/resources")
public class LearningResourceController {

    private final LearningResourceService learningResourceService;

    public LearningResourceController(LearningResourceService learningResourceService) {
        this.learningResourceService = learningResourceService;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getResource(@PathVariable Long id) {
        String title = learningResourceService.findTitleById(id);
        return Map.of(
                "id", id,
                "title", title
        );
    }
}
