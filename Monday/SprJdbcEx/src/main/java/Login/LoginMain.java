package Login;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class LoginMain {
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter UserName: ");
    String user=sc.next();
    System.out.println("Enter Passcode: ");
    String pass=sc.next();
    ApplicationContext ctx=new ClassPathXmlApplicationContext("login.xml");
    Loginpro login=(Loginpro) ctx.getBean("Login");
    System.out.println(login.authenticate(user,pass));
  }
}
