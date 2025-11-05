package ru_sky_recommendations.service.rule;

import ru_sky_recommendations.entity.Recommendation;

import java.util.Optional;
import java.util.UUID;

public interface RecommendationRuleSet {
    Optional<Recommendation> checkRules (UUID userId);
}
