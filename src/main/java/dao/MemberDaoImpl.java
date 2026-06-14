package dao;

import JDBC.JDBCUtil;
import vo.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MemberDaoImpl {
    private Connection conn = JDBCUtil.getConnection();

    public int create(Member member) throws SQLException {

        String sql = "insert into users values(DEFAULT,?,?,?,?,NOW())";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, member.getId());
            pstmt.setInt(2, member.getPassword());
            pstmt.setString(3, member.getName());
            pstmt.setString(4, member.getEmail());

            int result = pstmt.executeUpdate();

            if(result > 0 ) conn.commit();

            return result;
        }
    }

    public Member select(String id, int password) throws SQLException{
        String sql = "select * from users where id=? and password=?";
        Member member = null;
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            pstmt.setInt(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                member = new Member();
                member.setId(rs.getString("id"));
                member.setName(rs.getString("name"));
                member.setEmail(rs.getString("email"));
                member.setCreated(rs.getString("created_at"));
                return member;
            }
        }

        return null;
    }

    public Member existsById(String id) throws SQLException {
        String sql = "select * from users where id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Member member = new Member();
                member.setId(rs.getString("id"));
                return member;
            }
        }
        return null;
    }

    public int update(String name,String email, int password, String id) throws SQLException {
        String sql = "update users set name=? , email=? , password=? where id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1,name);
            pstmt.setString(2,email);
            pstmt.setString(3, String.valueOf(password));
            pstmt.setString(4,id);
            int result = pstmt.executeUpdate();

            return result;
        }
    }
}
