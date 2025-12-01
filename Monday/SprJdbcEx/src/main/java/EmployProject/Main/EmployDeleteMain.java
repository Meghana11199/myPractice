package EmployProject.Main;

import EmployProject.Dao.EmployDaoImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class EmployDeleteMain {
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Empno: ");
    int empno=sc.nextInt();
    ApplicationContext ctx=new ClassPathXmlApplicationContext("jdbc.xml");
    EmployDaoImpl impl=(EmployDaoImpl) ctx.getBean("employDao");
    System.out.println(impl.deleteEmployDao(empno));

  }
}
