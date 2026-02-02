package model;

	import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

	public class SignUpDAO {

	    private String dbURL = "jdbc:mysql://localhost:3306/yourdb?serverTimezone=Asia/Seoul";
	    private String dbUser = "root";
	    private String dbPass = "1234";

	    // DB 연결 메서드
	    private Connection getConnection() throws Exception {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        return DriverManager.getConnection(dbURL, dbUser, dbPass);
	    }

	    // ✅ 회원가입 (INSERT)
	    public int insertUser(SignUpDTO dto) {
	        String sql = "INSERT INTO users (email, password, username, useraddress) VALUES (?, ?, ?, ?)";
	        try (Connection conn = getConnection();
	             PreparedStatement pstmt = conn.prepareStatement(sql)) {

	            pstmt.setString(1, dto.getEmail());
	            pstmt.setString(2, dto.getPassword());
	            pstmt.setString(3, dto.getUsername());
	            pstmt.setString(4, dto.getUseraddress());

	            return pstmt.executeUpdate(); // 성공 시 1

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return 0;
	    }

	    // ✅ 로그인용 (이메일 + 비번 확인)
	    public SignUpDTO login(String email, String password) {
	        String sql = "SELECT * FROM users WHERE email=? AND password=?";
	        try (Connection conn = getConnection();
	             PreparedStatement pstmt = conn.prepareStatement(sql)) {

	            pstmt.setString(1, email);
	            pstmt.setString(2, password);
	            ResultSet rs = pstmt.executeQuery();

	            if (rs.next()) {
	                SignUpDTO dto = new SignUpDTO();
	                dto.setUserindex(rs.getInt("userindex"));
	                dto.setEmail(rs.getString("email"));
	                dto.setPassword(rs.getString("password"));
	                dto.setUsername(rs.getString("username"));
	                dto.setUseraddress(rs.getString("useraddress"));
	                return dto;
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return null;
	    }

	    // ✅ 회원정보 조회 (마이페이지)
	    public SignUpDTO getUserByEmail(String email) {
	        String sql = "SELECT * FROM users WHERE email=?";
	        try (Connection conn = getConnection();
	             PreparedStatement pstmt = conn.prepareStatement(sql)) {

	            pstmt.setString(1, email);
	            ResultSet rs = pstmt.executeQuery();

	            if (rs.next()) {
	                SignUpDTO dto = new SignUpDTO();
	                dto.setUserindex(rs.getInt("userindex"));
	                dto.setEmail(rs.getString("email"));
	                dto.setPassword(rs.getString("password"));
	                dto.setUsername(rs.getString("username"));
	                dto.setUseraddress(rs.getString("useraddress"));
	                return dto;
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return null;
	    }

	    // ✅ 회원정보 수정
	    public int updateUser(SignUpDTO dto) {
	        String sql = "UPDATE users SET username=?, useraddress=?, password=? WHERE email=?";
	        try (Connection conn = getConnection();
	             PreparedStatement pstmt = conn.prepareStatement(sql)) {

	            pstmt.setString(1, dto.getUsername());
	            pstmt.setString(2, dto.getUseraddress());
	            pstmt.setString(3, dto.getPassword());
	            pstmt.setString(4, dto.getEmail());

	            return pstmt.executeUpdate();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return 0;
	    }

	    // ✅ 회원 탈퇴
	    public int deleteUser(String email) {
	        String sql = "DELETE FROM users WHERE email=?";
	        try (Connection conn = getConnection();
	             PreparedStatement pstmt = conn.prepareStatement(sql)) {

	            pstmt.setString(1, email);
	            return pstmt.executeUpdate();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return 0;
	    }

	    // ✅ 전체 회원 목록 (관리자용)
	    public List<SignUpDTO> getAllUsers() {
	        List<SignUpDTO> list = new ArrayList<>();
	        String sql = "SELECT * FROM users";

	        try (Connection conn = getConnection();
	             PreparedStatement pstmt = conn.prepareStatement(sql);
	             ResultSet rs = pstmt.executeQuery()) {

	            while (rs.next()) {
	                SignUpDTO dto = new SignUpDTO();
	                dto.setUserindex(rs.getInt("userindex"));
	                dto.setEmail(rs.getString("email"));
	                dto.setPassword(rs.getString("password"));
	                dto.setUsername(rs.getString("username"));
	                dto.setUseraddress(rs.getString("useraddress"));
	                list.add(dto);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }
	}
	



	

	   
