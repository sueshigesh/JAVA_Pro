package com.example.rdsdemo;

/**
 * 接続情報を環境変数から読み込む設定クラス。
 * パスワードをソースコードに書かないための基本的な作法です。
 */
public record DbConfig(String host, int port, String database,
                       String user, String password, String sslMode) {

    public static DbConfig fromEnv() {
        return new DbConfig(
                required("DB_HOST"),
                Integer.parseInt(getOrDefault("DB_PORT", "5432")),
                required("DB_NAME"),
                required("DB_USER"),
                required("DB_PASSWORD"),
                // RDSでは SSL/TLS 接続を推奨。まずは require、本番では verify-full を推奨
                getOrDefault("DB_SSL_MODE", "require")
        );
    }

    public String jdbcUrl() {
        return "jdbc:postgresql://%s:%d/%s?sslmode=%s".formatted(host, port, database, sslMode);
    }

    private static String required(String key) {
        String v = System.getenv(key);
        if (v == null || v.isBlank()) {
            throw new IllegalStateException("環境変数 " + key + " が設定されていません");
        }
        return v;
    }

    private static String getOrDefault(String key, String def) {
        String v = System.getenv(key);
        return (v == null || v.isBlank()) ? def : v;
    }
}
