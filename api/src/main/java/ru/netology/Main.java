package ru.netology;

public class Main {
    public static void main(String[] args) {
        DbSetting setting = new DbSetting("jdbc://localhost:5432/app", "admin", "secret");
        Db db = new Db(setting);
        MyService service = new MyService(db);

        service.addEntity(1, "Первый");
        service.addEntity(2, "Второй");
        service.addEntity(3, "Третий");

        service.printAll();
    }
}
