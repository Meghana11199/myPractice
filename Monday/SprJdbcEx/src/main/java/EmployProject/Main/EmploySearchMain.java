package EmployProject.Main;

import EmployProject.Dao.EmployDaoImpl;
import EmployProject.Model.Employ;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class EmploySearchMain {
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter employ no:");
    int empno=sc.nextInt();

    ApplicationContext ctx=new ClassPathXmlApplicationContext("jdbc.xml");
    EmployDaoImpl impl=(EmployDaoImpl) ctx.getBean("employDao");
    Employ employ=impl.searchEmployDao(empno);
    if(employ!=null){
      System.out.println(employ);
    }
    else{
      System.out.println("Employ Not Found");
    }

  }
}
