package ru.olgapopova.db;

import org.springframework.jdbc.core.RowMapper;
import ru.olgapopova.data.Category;
import ru.olgapopova.entity.AccountEntity;
import ru.olgapopova.entity.SpendEntity;

import java.sql.ResultSet;
import java.sql.SQLException;

public class SpendEntityRowMapper implements RowMapper<SpendEntity> {
    @Override
    public SpendEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new SpendEntity()
                .setId(rs.getInt("account_id"))
                .setSpendcategory(Category.valueOf(rs.getString("spend_category")))
                .setSpend(rs.getInt("spend"));
    }
}
