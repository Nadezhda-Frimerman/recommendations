package ru_sky_recommendations.repository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru_sky_recommendations.entity.TransactionType;

import java.math.BigDecimal;
import java.util.UUID;

@Repository
public class TransactionRepository {
    private final JdbcTemplate jdbcTemplate;

    public TransactionRepository(@Qualifier("transactionJdbcTemplate") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


//    @PostConstruct
//    public void initUser(){
//        List<Map<String, Object>> maps = jdbcTemplate.queryForList("SELECT * FROM transactions");
//        System.out.println(maps);
//    }


    public BigDecimal getTransactionSum(UUID userId, String productType, TransactionType transactionType) {
        BigDecimal transactionSum = jdbcTemplate.queryForObject(
                """
                        SELECT SUM(t.amount)
                        FROM transactions t
                        INNER JOIN products p ON t.product_id = p.id
                        WHERE t.user_id = ? AND p.TYPE = ? AND t.TYPE = ?""",
                BigDecimal.class,
                userId, productType, transactionType.name());
        if (transactionSum != null) {
            return transactionSum;
        } else {
            return BigDecimal.valueOf(0);
        }
    }

    public boolean getUse(UUID userId, String productType) {
        Integer count = jdbcTemplate.queryForObject(
                """
                        SELECT COUNT (p.TYPE) AS Count
                        FROM transactions t
                        INNER JOIN products p ON t.product_id = p.id
                        WHERE t.user_id = ? AND p.TYPE = ?""",
                Integer.class,
                userId, productType);
        if (count != null) {
            return count != 0;
        } else {
            return false;
        }
    }

}
