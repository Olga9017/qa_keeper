package ru.olgapopova;

import org.springframework.jdbc.core.JdbcTemplate;
import ru.olgapopova.db.DataSourceProvider1;
import ru.olgapopova.entity.AccountEntity;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        JdbcTemplate template = new JdbcTemplate(DataSourceProvider1.INSTANCE.getDataSource());

        String accountName = JOptionPane.showInputDialog("Введите ваше имя:");
        int balance = Integer.parseInt(JOptionPane.showInputDialog("Введите баланс:"));

        AccountEntity account = new AccountEntity()
                .setName(accountName)
                .setValue(balance);

        template.update("INSERT INTO account (name, value) values (?, ?)", account.getName(), account.getValue());
    }
}
