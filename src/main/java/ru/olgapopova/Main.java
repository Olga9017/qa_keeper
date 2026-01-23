package ru.olgapopova;

import org.springframework.jdbc.core.JdbcTemplate;
import ru.olgapopova.db.AccountRepository;
import ru.olgapopova.db.impl.PostgresAccountRepository;
import ru.olgapopova.entity.AccountEntity;
import ru.olgapopova.service.Application;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        new Application().run();
    }
}
