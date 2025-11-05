package ru_sky_recommendations.service.rule;

import org.springframework.stereotype.Component;
import ru_sky_recommendations.entity.Recommendation;
import ru_sky_recommendations.repository.TransactionRepository;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static ru_sky_recommendations.entity.ProductType.*;
import static ru_sky_recommendations.entity.TransactionType.DEPOSIT;

@Component
public class RecommendationRuleInvest implements RecommendationRuleSet {
    private TransactionRepository transactionRepository;
    private final Recommendation recInvest = new Recommendation(UUID.fromString("147f6a0f-3b91-413b-ab99-87f081d60d5a"),
            "Invest 500",
            "Откройте свой путь к успеху с индивидуальным инвестиционным счетом (ИИС) от нашего банка! " +
                    "Воспользуйтесь налоговыми льготами и начните инвестировать с умом. " +
                    "Пополните счет до конца года и получите выгоду в виде вычета на взнос в следующем налоговом периоде. " +
                    "Не упустите возможность разнообразить свой портфель, снизить риски и следить за актуальными рыночными тенденциями. " +
                    "Откройте ИИС сегодня и станьте ближе к финансовой независимости!");

    public RecommendationRuleInvest(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Optional<Recommendation> checkRules(UUID userId) {
        Recommendation rec;
        if (transactionRepository.getUse(userId, DEBIT)
                && !transactionRepository.getUse(userId, INVEST)
                && transactionRepository.getTransactionSum(userId, SAVING, DEPOSIT).compareTo(BigDecimal.valueOf(1000)) > 0) {
            return Optional.of(recInvest);
        }
        return Optional.empty();
    }
}
