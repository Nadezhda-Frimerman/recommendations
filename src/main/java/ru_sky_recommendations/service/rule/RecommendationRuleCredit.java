package ru_sky_recommendations.service.rule;

import org.springframework.stereotype.Component;
import ru_sky_recommendations.entity.Recommendation;
import ru_sky_recommendations.repository.TransactionRepository;


import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static ru_sky_recommendations.entity.ProductType.CREDIT;
import static ru_sky_recommendations.entity.ProductType.DEBIT;
import static ru_sky_recommendations.entity.TransactionType.DEPOSIT;
import static ru_sky_recommendations.entity.TransactionType.WITHDRAW;

@Component
public class RecommendationRuleCredit implements RecommendationRuleSet {
    private TransactionRepository transactionRepository;
    private final Recommendation recCredit = new Recommendation(UUID.fromString("ab138afb-f3ba-4a93-b74f-0fcee86d447f"),
            "Credit",
            "Откройте мир выгодных кредитов с нами!\n" +
                    "\n" +
                    "Ищете способ быстро и без лишних хлопот получить нужную сумму? Тогда наш выгодный кредит — именно то, что вам нужно! Мы предлагаем низкие процентные ставки, гибкие условия и индивидуальный подход к каждому клиенту.\n" +
                    "\n" +
                    "Почему выбирают нас:\n" +
                    "\n" +
                    "Быстрое рассмотрение заявки. Мы ценим ваше время, поэтому процесс рассмотрения заявки занимает всего несколько часов.\n" +
                    "\n" +
                    "Удобное оформление. Подать заявку на кредит можно онлайн на нашем сайте или в мобильном приложении.\n" +
                    "\n" +
                    "Широкий выбор кредитных продуктов. Мы предлагаем кредиты на различные цели: покупку недвижимости, автомобиля, образование, лечение и многое другое.\n" +
                    "\n" +
                    "Не упустите возможность воспользоваться выгодными условиями кредитования от нашей компании!");

    public RecommendationRuleCredit(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Optional<Recommendation> checkRules(UUID userId) {
        if (!transactionRepository.getUse(userId, CREDIT)
                && transactionRepository.getTransactionSum(userId, DEBIT, DEPOSIT).compareTo(transactionRepository.getTransactionSum(userId, DEBIT, WITHDRAW)) > 0
                && (transactionRepository.getTransactionSum(userId, DEBIT, WITHDRAW).compareTo(BigDecimal.valueOf(100000)) > 0)) {
            return Optional.of(recCredit);
        }
        return Optional.empty();
    }
}
