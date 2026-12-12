package ru.netology;

import java.util.List;

public class MyService {
    private final Db db;

    public MyService(Db db) {
        this.db = db;
    }

    public void addEntity(int id, String name) {
        db.save(new MyEntity(id, name));
    }

    public void printAll() {
        List<MyEntity> all = db.findAll();
        System.out.println("Всего записей: " + all.size());
        for (MyEntity e : all) {
            System.out.println(e);
        }
    }
}
