package EmployProject.Main;

import EmployProject.Dao.EmployDaoImpl;
import EmployProject.Model.Employ;
import EmployProject.Model.Gender;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class EmployAddMain {
  public static void main(String[] args){
    Employ employ=new Employ();
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Employ no:");
    employ.setEmpno(Integer.parseInt(sc.next()));
    System.out.println("Enter Employ name:");
    employ.setEmpname(sc.next());
    System.out.println("Enter Gender:");
    employ.setGender(Gender.valueOf(sc.next()));
    System.out.println("Enter Employ dept:");
    employ.setDept(sc.next());
    System.out.println("Enter Employ desig");
    employ.setDesig(sc.next());
    System.out.println("Enter Employ salary");
    employ.setBasic(sc.nextDouble());
    ApplicationContext ctx=new ClassPathXmlApplicationContext("jdbc.xml");
    EmployDaoImpl impl=(EmployDaoImpl) ctx.getBean("employDao");
    System.out.println(impl.addEmployDao(employ));
  }
}
