package com.example.rdsdemo;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

public class UserRepository {

    private final DataSource ds;

    public UserRepository(DataSource ds) {
        this.ds = ds;
    }

    /** resources/schema.sql を実行してテーブルを作成 */
    public void initSchema() throws SQLException, IOException {
        String sql;
        try (InputStream in = getClass().getResourceAsStream("/schema.sql")) {
            if (in == null) throw new IOException("schema.sql が見つかりません");
            sql = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
        try (Connection con = ds.getConnection(); Statement st = con.createStatement()) {
            st.execute(sql);
        }
    }

    public long insert(String name, String email, String deptCd) throws SQLException {
        String sql = "INSERT INTO tbl_m_users (name, email, dept_cd) VALUES (?, ?, ?) RETURNING id";
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, deptCd);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getLong(1);
            }
        }
    }

    public Optional<User> findById(long id) throws SQLException {
        String sql = "SELECT id, name, email, created_at FROM tbl_m_users WHERE id = ?";
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(map(rs)) : Optional.empty();
            }
        }
    }

    public List<User> findAll() throws SQLException {
        String sql = "SELECT id, name, email, created_at FROM tbl_m_users ORDER BY id";
        List<User> list = new ArrayList<>();
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public int updateName(long id, String name) throws SQLException {
        String sql = "UPDATE tbl_m_users SET name = ? WHERE id = ?";
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setLong(2, id);
            return ps.executeUpdate();
        }
    }

    public int delete(long id) throws SQLException {
        String sql = "DELETE FROM tbl_m_users WHERE id = ?";
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate();
        }
    }

    private static User map(ResultSet rs) throws SQLException {
        return new User(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getObject("created_at", OffsetDateTime.class));
    }
}
