package ru.olgapopova.service;

import ru.olgapopova.data.Category;
import ru.olgapopova.db.AccountRepository;
import ru.olgapopova.db.SpendRepository;
import ru.olgapopova.db.impl.PostgresAccountRepository;
import ru.olgapopova.db.impl.PostgresSpendRepository;
import ru.olgapopova.entity.AccountEntity;
import ru.olgapopova.entity.SpendEntity;

import javax.swing.*;
import java.util.Arrays;

public class SpendService {

    private SpendRepository spendRepository = new PostgresSpendRepository();
    private AccountRepository accountRepository = new PostgresAccountRepository();

    public void doSpend(AccountEntity account) {
        int index = JOptionPane.showOptionDialog(
                null,
                "Категория",
                "Выберите категорию траты",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                Arrays.stream(Category.values()).map(Category::getDescription).toArray(String[]::new),
                Category.BAR.getDescription()
        );

        Category selected = Category.values()[index];
        int sendValue = Integer.parseInt(
                JOptionPane.showInputDialog("Введите размер траты")
        );
        if (isSpendAcceptedForGivenUser(account, sendValue)) {
            SpendEntity spend = new SpendEntity()
                    .setSpend(sendValue)
                    .setSpendcategory(selected)
                    .setAccountId(account.getId());

            spendRepository.addSpend(spend);

            account.setValue(account.getValue() - sendValue);
            accountRepository.updateAccount(account);

        } else {
            JOptionPane.showMessageDialog(null,
                    "Невозможно совершить списание",
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public void showAllSpends(AccountEntity account) {
        Object[][] rows =  spendRepository.getAllForAccount(account)
                .stream()
                .map(spend -> new Object[]{spend.getSpendcategory().getDescription(), spend.getSpend()})
                .toArray(Object[][]::new);

        Object[] headers = {"Категория", "Размер траты"};

        JTable table = new JTable(rows, headers);
        JOptionPane.showMessageDialog(null, new JScrollPane(table));
    }

    private boolean isSpendAcceptedForGivenUser(AccountEntity givenUser, int spend) {
        if (spend <= 0) {
            return false;
        }
        if (givenUser.getValue() < spend) {
            return false;
        }
        return true;
    }

}
