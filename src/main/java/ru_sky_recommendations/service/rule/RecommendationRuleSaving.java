package ru_sky_recommendations.service.rule;

import org.springframework.stereotype.Component;
import ru_sky_recommendations.entity.Recommendation;
import ru_sky_recommendations.repository.TransactionRepository;


import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static ru_sky_recommendations.entity.ProductType.DEBIT;
import static ru_sky_recommendations.entity.ProductType.SAVING;
import static ru_sky_recommendations.entity.TransactionType.DEPOSIT;
import static ru_sky_recommendations.entity.TransactionType.WITHDRAW;

@Component
public class RecommendationRuleSaving implements RecommendationRuleSet {
    private TransactionRepository transactionRepository;
    private final Recommendation recSaving = new Recommendation(UUID.fromString("59efc529-2fff-41af-baff-90ccd7402925"),
            "Top Saving",
            "Откройте свою собственную «Копилку» с нашим банком! «Копилка» — это уникальный банковский инструмент, который поможет вам легко и удобно накапливать деньги на важные цели. Больше никаких забытых чеков и потерянных квитанций — всё под контролем!\n" +
                    "\n" +
                    "Преимущества «Копилки»:\n" +
                    "\n" +
                    "Накопление средств на конкретные цели. Установите лимит и срок накопления, и банк будет автоматически переводить определенную сумму на ваш счет.\n" +
                    "\n" +
                    "Прозрачность и контроль. Отслеживайте свои доходы и расходы, контролируйте процесс накопления и корректируйте стратегию при необходимости.\n" +
                    "\n" +
                    "Безопасность и надежность. Ваши средства находятся под защитой банка, а доступ к ним возможен только через мобильное приложение или интернет-банкинг.\n" +
                    "\n" +
                    "Начните использовать «Копилку» уже сегодня и станьте ближе к своим финансовым целям!");

    public RecommendationRuleSaving(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Optional<Recommendation> checkRules(UUID userId) {
        Recommendation rec;
        if (transactionRepository.getUse(userId, DEBIT)
                && ((transactionRepository.getTransactionSum(userId, DEBIT, DEPOSIT).compareTo(BigDecimal.valueOf(50000)) >= 0)
                || (transactionRepository.getTransactionSum(userId, SAVING, DEPOSIT).compareTo(BigDecimal.valueOf(50000)) >= 0))
                && transactionRepository.getTransactionSum(userId, DEBIT, DEPOSIT).compareTo(transactionRepository.getTransactionSum(userId, DEBIT, WITHDRAW)) > 0) {
            return Optional.of(recSaving);
        }
        return Optional.empty();
    }
}
