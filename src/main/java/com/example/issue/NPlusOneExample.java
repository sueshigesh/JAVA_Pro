package com.example.issue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class NPlusOneExample {

    public static void main(String[] args) throws Exception {

    	final String endpoint = "database-1.cbu2kkkq629j.ap-southeast-2.rds.amazonaws.com";
    	final String port = "5432";
    	final String database = "postgres";
        
    	final String url = "jdbc:postgresql://"
                + endpoint + ":"
                + port + "/"
                + database
                + "?sslmode=require";

    	final String user = "postgres";
    	final String password = "19920309";

        try (Connection con =
                DriverManager.getConnection(url, user, password)) {

            // ① ユーザー一覧を取得
        	final String sql = "SELECT dept_cd, name FROM tbl_m_users";

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                	String deptCd = rs.getString("dept_cd");
                    String name = rs.getString("name");

                    System.out.println("名前：" + name);

                    // ② ユーザーごとに詳細情報を取得
                    final String detailSql =
                        "SELECT dept_name FROM tbl_m_department "
                        + "WHERE dept_cd = ?";

                    try (PreparedStatement detailPs =
                            con.prepareStatement(detailSql)) {

                        detailPs.setString(1, deptCd);

                        try (ResultSet detailRs =
                                detailPs.executeQuery()) {

                            if (detailRs.next()) {
                                System.out.println(
                                    "部署：" +
                                    detailRs.getString("dept_name")
                                );
                            }
                        }
                    }
                }
            }
        }
    }
}
