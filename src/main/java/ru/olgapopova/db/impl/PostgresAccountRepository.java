package ru.olgapopova.db.impl;

import org.jspecify.annotations.Nullable;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import ru.olgapopova.db.AccountEntityRowMapper;
import ru.olgapopova.db.AccountRepository;
import ru.olgapopova.db.DataSourceProvider1;
import ru.olgapopova.entity.AccountEntity;

import java.util.List;

public class PostgresAccountRepository implements AccountRepository {

    private static final JdbcTemplate template =
            new JdbcTemplate(DataSourceProvider1.INSTANCE.getDataSource());

    @Override
    public List<AccountEntity> getAll() {
        return template.query("SELECT * FROM account", new AccountEntityRowMapper());
    }

    @Override
    public @Nullable AccountEntity getByName(String accountName) {
        try {
            return template.queryForObject("SELECT * FROM account WHERE name = ?", new AccountEntityRowMapper(), accountName);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void addAccount(AccountEntity account) {
        template.update("INSERT INTO account (name, value) values (?, ?)", account.getName(), account.getValue());
    }

    @Override
    public void updateAccount(AccountEntity account) {
        template.update("UPDATE account SET name = ?, value = ?", account.getName(), account.getValue());
    }
}
