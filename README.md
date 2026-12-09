# rds-java-sample

AWS RDS (PostgreSQL) に JDBC + HikariCP で接続し、CRUD を行う最小サンプルです。

## 構成
```
src/main/java/com/example/rdsdemo/
  App.java               実行エントリポイント
  DbConfig.java          環境変数から接続情報を読む
  DataSourceFactory.java HikariCP の生成
  UserRepository.java    CRUD (PreparedStatement)
  User.java              record
src/main/resources/schema.sql
```

## 前提
- Java 17+ / Maven 3.9+
- RDS for PostgreSQL インスタンス作成済み

## RDS側の事前準備 (つまずきやすい点)
1. **セキュリティグループ**: インバウンドで 5432/TCP を、接続元 (自分のIP or EC2のSG) から許可
2. **パブリックアクセス**: ローカルPCから直接つなぐ場合は「パブリックアクセス: あり」+ パブリックサブネット。
   本番は非公開にして EC2 / VPN / Session Manager のポートフォワード経由を推奨
3. 接続先は RDS コンソールの「エンドポイント」を `DB_HOST` に指定

## 実行
```bash
cp .env.example .env     # 値を編集
source .env
mvn compile exec:java
```

## MySQL / MariaDB を使う場合
- pom.xml: `org.postgresql:postgresql` → `com.mysql:mysql-connector-j:9.1.0`
- `DbConfig.jdbcUrl()`: `jdbc:mysql://host:3306/db?sslMode=REQUIRED`
- schema.sql: `BIGSERIAL` → `BIGINT AUTO_INCREMENT`、`TIMESTAMPTZ` → `TIMESTAMP`
- `UserRepository.insert`: `RETURNING` は使えないため `Statement.RETURN_GENERATED_KEYS` を使用

## 本番向けの発展
- パスワードは AWS Secrets Manager から取得 (AWS SDK v2 `SecretsManagerClient`)
- IAM データベース認証 (`RdsUtilities.generateAuthenticationToken`)
- `sslmode=verify-full` + RDS のグローバル CA バンドルを使ってサーバー証明書を検証
