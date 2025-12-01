package EmployProject.Dao;

import EmployProject.Model.Employ;

import java.util.List;

public interface EmployDao {
  public List<Employ> showEmployDao();
  public Employ searchEmployDao(int empno);
  public String addEmployDao(Employ employ);
  public String updateEmployDao(Employ employ);
  public String deleteEmployDao(int empno);

}
