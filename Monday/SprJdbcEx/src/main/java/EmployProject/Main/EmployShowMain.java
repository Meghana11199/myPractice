package EmployProject.Main;

import EmployProject.Dao.EmployDaoImpl;
import EmployProject.Model.Employ;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

public class EmployShowMain {
  public static void main(String[] args){
    ApplicationContext ctx=new ClassPathXmlApplicationContext("jdbc.xml");
    EmployDaoImpl employdao=(EmployDaoImpl) ctx.getBean("employDao");
    List<Employ> emplist=employdao.showEmployDao();
    for(Employ emp:emplist){
      System.out.println(emp);
    }
  }
}
