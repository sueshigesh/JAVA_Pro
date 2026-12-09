package com.example.rdsdemo;

import com.zaxxer.hikari.HikariDataSource;

public class App {

    public static void main(String[] args) throws Exception {
        DbConfig cfg = DbConfig.fromEnv();
        System.out.println("接続先: " + cfg.jdbcUrl());

        try (HikariDataSource ds = DataSourceFactory.create(cfg)) {
            UserRepository repo = new UserRepository(ds);

            // 1. スキーマ作成
            repo.initSchema();

            // 2. INSERT
            String email = "taro+" + System.currentTimeMillis() + "@example.com";
            long id = repo.insert("山田 太郎", email, "01");
            System.out.println("INSERT 完了: id=" + id);

            // 3. SELECT
            repo.findById(id).ifPresent(u -> System.out.println("取得: " + u));

            // 4. UPDATE
            repo.updateName(id, "山田 次郎");

            // 5. 一覧
            System.out.println("--- users 一覧 ---");
            repo.findAll().forEach(System.out::println);

            // 6. DELETE (残したい場合はコメントアウト)
//            repo.delete(id);
//            System.out.println("DELETE 完了: id=" + id);
        }
    }
}
