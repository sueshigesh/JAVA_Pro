package com.example.rdsdemo;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public final class DataSourceFactory {

    private DataSourceFactory() {}

    public static HikariDataSource create(DbConfig cfg) {
        HikariConfig hc = new HikariConfig();
        hc.setJdbcUrl(cfg.jdbcUrl());
        hc.setUsername(cfg.user());
        hc.setPassword(cfg.password());

        hc.setMaximumPoolSize(5);          // サンプルなので小さめ
        hc.setMinimumIdle(1);
        hc.setConnectionTimeout(10_000);   // 接続できない場合(SG設定ミス等)に早く気づける
        hc.setPoolName("rds-sample-pool");
        return new HikariDataSource(hc);
    }
}
