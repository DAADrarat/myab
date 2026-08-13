package ab;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AddrBookDAO {
	static String url = "jdbc:mysql://localhost:3306/newhr";
	static String userName = "root";
	static String password = "rootroot";
	
	
	//부서목록을 리턴함 - 이름, 전달받을 데이터, 리턴 타입, 뭘 하는지를 코딩
	//메서드 헤더
	public static List<AddrBookTO> getList() {
		List<AddrBookTO> result = new ArrayList<AddrBookTO>();
		try(Connection conn = DBUtil.getConnection();) {
			String sql = "select * from addrbook";
			PreparedStatement psmt = conn.prepareStatement(sql);
			ResultSet rs = psmt.executeQuery();
			while (rs.next()) {
				AddrBookTO ab = new AddrBookTO();
				ab.setAbId(rs.getInt("ab_id"));
				ab.setAbName(rs.getString("ab_name"));
				ab.setAbComdept(rs.getString("ab_comdept"));   
				ab.setAbEmail(rs.getString("ab_email"));   
				ab.setAbBirth(rs.getString("ab_birth"));       
				ab.setAbTel(rs.getString("ab_tel"));       
				ab.setAbMemo(rs.getString("ab_memo"));        
				result.add(ab);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}


	public static int insert(AddrBookTO to) {
		int result = -1;
		try(Connection conn = DBUtil.getConnection();) {
		String sql = "insert into addrbook(ab_name, ab_email, ab_comdept, ab_birth, ab_tel, ab_memo) values(?,?,?,?,?,?)";
		PreparedStatement psmt = conn.prepareStatement(sql);
		psmt.setString(1, to.abName);
		psmt.setString(2, to.abEmail);
		psmt.setString(3, to.abComdept);
		psmt.setString(4, to.abBirth);
		psmt.setString(5, to.abTel);
		psmt.setString(6, to.abMemo);
		//2,3,4,5,6
		result = psmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
		
	}
	
}