package com.example.issue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SqlSample {

    public static void main(String[] args) throws Exception {
    	
    	String deptCd = null;
    	
    	if (args != null) {
    		deptCd = args[0];
    	}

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
        	final String sql =
                    "SELECT * FROM tbl_m_users " +
                            "WHERE dept_cd = '" + deptCd + "'";

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String name = rs.getString("name");

                    System.out.println("名前：" + name);

                }
            }
        }
    }
}
