package com.example.issue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class NPlusOneExample2 {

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
        	StringBuilder builder = new StringBuilder();
        	builder.append("SELECT"); 
        	builder.append("    users.name AS name");
        	builder.append("    , dept.dept_name as dept_name "); 
        	builder.append("FROM");
        	builder.append("    tbl_m_users users"); 
        	builder.append("    Inner Join tbl_m_department dept"); 
        	builder.append("        On users.dept_cd = dept.dept_cd"); 
    	
            try (PreparedStatement ps = con.prepareStatement(builder.toString());
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String name = rs.getString("name");
                    String deptName = rs.getString("dept_name");
                    System.out.println("名前：" + name + " 部署：" + deptName);
                    
                }
            }
        }
    }
}
