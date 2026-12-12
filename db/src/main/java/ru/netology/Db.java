package ru.netology;

import java.util.ArrayList;
import java.util.List;

public class Db {
    private final DbSetting setting;
    private final List<MyEntity> entities = new ArrayList<>();

    public Db(DbSetting setting) {
        this.setting = setting;
    }

    public void save(MyEntity entity) {
        entities.add(entity);
        System.out.println("Сохранено в " + setting.getUrl() + ": " + entity);
    }

    public List<MyEntity> findAll() {
        return new ArrayList<>(entities);
    }
}
