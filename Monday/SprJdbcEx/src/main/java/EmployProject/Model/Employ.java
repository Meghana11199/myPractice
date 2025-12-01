package EmployProject.Model;

public class Employ {
  private int empno;
  private String empname;
  private Gender gender;
  private String dept;
  private String desig;
  private double basic;
public Employ(){ }
  public Employ(int empno, String empname, Gender gender, String dept, String desig, double basic) {
    this.empno = empno;
    this.empname = empname;
    this.gender = gender;
    this.dept = dept;
    this.desig = desig;
    this.basic = basic;
  }

  public int getEmpno() {
    return empno;
  }

  public void setEmpno(int empno) {
    this.empno = empno;
  }

  public String getEmpname() {
    return empname;
  }

  public void setEmpname(String empname) {
    this.empname = empname;
  }

  public Gender getGender() {
    return gender;
  }

  public void setGender(Gender gender) {
    this.gender = gender;
  }

  public String getDept() {
    return dept;
  }

  public void setDept(String dept) {
    this.dept = dept;
  }

  public String getDesig() {
    return desig;
  }

  public void setDesig(String desig) {
    this.desig = desig;
  }

  public double getBasic() {
    return basic;
  }

  public void setBasic(double basic) {
    this.basic = basic;
  }

  @Override
  public String toString() {
    return "Employ{" +
      "empno=" + empno +
      ", empname='" + empname + '\'' +
      ", gender=" + gender +
      ", dept='" + dept + '\'' +
      ", desig='" + desig + '\'' +
      ", basic='" + basic + '\'' +
      '}';
  }
}
