package ru_sky_recommendations.service;

import org.springframework.stereotype.Service;
import ru_sky_recommendations.entity.Recommendation;
import ru_sky_recommendations.service.rule.RecommendationRuleSet;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public final class RecommendationsService {
    private List<RecommendationRuleSet> sets;

    public RecommendationsService(List<RecommendationRuleSet> sets) {
        this.sets = sets;

    }

    public List<Recommendation> createRecommendations(UUID userId) {
        List<Recommendation> result = new ArrayList<>();
        for (RecommendationRuleSet set : sets) {
            Optional<Recommendation> recommendation = set.checkRules(userId);
            recommendation.ifPresent(r -> result.add(r));
        }
        return result;


    }
}
