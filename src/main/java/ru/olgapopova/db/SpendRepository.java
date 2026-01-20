package ru.olgapopova.db;

import ru.olgapopova.entity.SpendEntity;

import java.util.List;

public interface SpendRepository {
    List<SpendEntity> getAll();
}
