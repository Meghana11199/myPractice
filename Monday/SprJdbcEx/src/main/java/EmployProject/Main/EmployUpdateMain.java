package EmployProject.Main;

import EmployProject.Dao.EmployDaoImpl;
import EmployProject.Model.Employ;
import EmployProject.Model.Gender;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

import static java.lang.Integer.parseInt;

public class EmployUpdateMain {
  public static void main(String[] args){
    Employ employ=new Employ();
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Employ No:");
    employ.setEmpno(Integer.parseInt(sc.next()));
    System.out.println("Enter Employ name:");
    employ.setEmpname(sc.next());
    System.out.println("Enter Gender:");
    employ.setGender(Gender.valueOf(sc.next()));
    System.out.println("Enter Employ Dept:");
    employ.setDept(sc.next());
    System.out.println("Enter Employ Desig:");
    employ.setDesig(sc.next());
    System.out.println("Enter Employ Salary");
    employ.setBasic(sc.nextDouble());
    ApplicationContext ctx=new ClassPathXmlApplicationContext("jdbc.xml");
    EmployDaoImpl impl=(EmployDaoImpl) ctx.getBean("employDao");
    System.out.println(impl.updateEmployDao(employ));

  }
}
