package ru.olgapopova.db.impl;

import org.springframework.jdbc.core.JdbcTemplate;
import ru.olgapopova.db.AccountEntityRowMapper;
import ru.olgapopova.db.DataSourceProvider1;
import ru.olgapopova.db.SpendEntityRowMapper;
import ru.olgapopova.db.SpendRepository;
import ru.olgapopova.entity.AccountEntity;
import ru.olgapopova.entity.SpendEntity;

import java.util.List;

public class PostgresSpendRepository implements SpendRepository {

    private static final JdbcTemplate template =
            new JdbcTemplate(DataSourceProvider1.INSTANCE.getDataSource());


    @Override
    public List<SpendEntity> getAllForAccount(AccountEntity account) {
        return template.query("SELECT * FROM spend WHERE account_id = ?",
                new SpendEntityRowMapper(),
                account.getId());


    }

    @Override
    public void addSpend (SpendEntity spend) {
        template.update("INSERT INTO spend (account_id, spend_category, spend) values (?, ?, ?)",
                spend.getAccountId(),
                spend.getSpendcategory().toString(),
                spend.getSpend());
    }
}
