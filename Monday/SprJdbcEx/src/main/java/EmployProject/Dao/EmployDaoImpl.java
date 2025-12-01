package EmployProject.Dao;

import EmployProject.Model.Employ;
import EmployProject.Model.Gender;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class EmployDaoImpl implements EmployDao{

  private JdbcTemplate jdbcTemplate;

  public JdbcTemplate getJdbcTemplate() {
    return jdbcTemplate;
  }

  public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  @Override
  public List<Employ> showEmployDao() {
    String cmd="select * from employ";
    List<Employ> employlist=jdbcTemplate.query(cmd, new RowMapper<Employ>() {
      @Override
      public Employ mapRow(ResultSet resultSet, int i) throws SQLException {
        Employ employ=new Employ();
        employ.setEmpno(resultSet.getInt("empno"));
        employ.setEmpname(resultSet.getString("empname"));
        employ.setGender(Gender.valueOf(resultSet.getString("gender")));
        employ.setDept(resultSet.getString("dept"));
        employ.setDesig(resultSet.getString("desig"));
        employ.setBasic(resultSet.getDouble("basic"));
        return employ;
      }
    });
    return employlist;
  }

  @Override
  public Employ searchEmployDao(int empno) {
    String cmd="select * from employ where empno=?";
    List<Employ> employlist=jdbcTemplate.query(cmd, new Object[]{empno},new RowMapper<Employ>() {
      @Override
      public Employ mapRow(ResultSet resultSet, int i) throws SQLException {
        Employ employ=new Employ();
        employ.setEmpno(resultSet.getInt("empno"));
        employ.setEmpname(resultSet.getString("empname"));
        employ.setGender(Gender.valueOf(resultSet.getString("gender")));
        employ.setDept(resultSet.getString("dept"));
        employ.setDesig(resultSet.getString("desig"));
        employ.setBasic(resultSet.getDouble("basic"));
        return employ;
      }
    });
    if(employlist.size()!=0){
      return employlist.get(0);
    }
    return null;
  }

  @Override
  public String addEmployDao(Employ employ) {
    String cmd="insert into employ(empno,empname,gender,dept,desig,basic) values(?,?,?,?,?,?)";
    jdbcTemplate.update(cmd, new Object[]{employ.getEmpno(),employ.getEmpname(),employ.getGender().toString(),
    employ.getDept(),employ.getDesig(),employ.getBasic()});
    return "Employ Record added successfully";
  }

  @Override
  public String updateEmployDao(Employ employ) {
    String cmd="update employ set empname=?,gender=?,dept=?,desig=?,basic=? where empno=?";
    jdbcTemplate.update(cmd,new Object[]{employ.getEmpname(),employ.getGender().toString(),
      employ.getDept(),employ.getDesig(),employ.getBasic(),employ.getEmpno()
  });
    return "Employ record updated Successfully";
  }

  @Override
  public String deleteEmployDao(int empno) {
    String cmd="delete from employ where empno=?";
    jdbcTemplate.update(cmd,new Object[]{empno});
    return "Record deleted";
  }
}
