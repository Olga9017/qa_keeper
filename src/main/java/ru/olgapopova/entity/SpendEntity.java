package ru.olgapopova.entity;

import ru.olgapopova.data.Category;

public class SpendEntity {
    private int id;
    private int accountId;
    private Category spendcategory;
    private int spend;

    public int getId() {
        return id;
    }

    public SpendEntity setId(int id) {
        this.id = id;
        return this;
    }

    public int getAccountId() {
        return accountId;
    }

    public SpendEntity setAccountId(int accountId) {
        this.accountId = accountId;
        return this;
    }

    public Category getSpendcategory() {
        return spendcategory;
    }

    public SpendEntity setSpendcategory(Category spendcategory) {
        this.spendcategory = spendcategory;
        return this;
    }

    public int getSpend() {
        return spend;
    }

    public SpendEntity setSpend(int spend) {
        this.spend = spend;
        return this;
    }
}
