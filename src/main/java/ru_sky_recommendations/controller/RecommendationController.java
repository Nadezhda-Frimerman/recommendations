package ru_sky_recommendations.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru_sky_recommendations.entity.Recommendation;
import ru_sky_recommendations.service.RecommendationsService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
public class RecommendationController {
    private final RecommendationsService recommendatoinsService;

    public RecommendationController(RecommendationsService recommendatoinsService) {
        this.recommendatoinsService = recommendatoinsService;
    }

    @GetMapping("/recommendation")
    public List<Recommendation> getRecommendationsForUser(@RequestParam("user_id") UUID userId) {
        return recommendatoinsService.createRecommendations (userId);
    }
}
