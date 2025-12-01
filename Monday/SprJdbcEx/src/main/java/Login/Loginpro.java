package Login;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class Loginpro {
  private JdbcTemplate jdbcTemplate;

  public JdbcTemplate getJdbcTemplate() {
    return jdbcTemplate;
  }

  public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  public String authenticate(String userName,String passCode){
    String cmd="select count(*) cnt from login where userName=? AND passCode=?";
    List<Integer> count=jdbcTemplate.query(cmd, new Object[]{userName, passCode}, new RowMapper<Integer>() {
      @Override
      public Integer mapRow(ResultSet rs, int rowNum) throws SQLException {
        return rs.getInt("cnt");
      }
    });
    if(count.get(0)==1){
      return "Valid Credentials";
    }
    else{
      return "Invalid Credentials";
    }
  }
}
