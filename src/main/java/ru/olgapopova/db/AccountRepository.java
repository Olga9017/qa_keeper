package ru.olgapopova.db;

import ru.olgapopova.entity.AccountEntity;

import java.util.List;

public interface AccountRepository {

    List <AccountEntity> getAll();
    AccountEntity getByName();
}
