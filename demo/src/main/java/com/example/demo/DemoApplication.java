package com.example.demo;
import com.example.refrenceType.a;
import com.example.collections.Employee;
import com.example.callingConstructor.person;
import org.apache.catalina.Context;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.example.autowiringUsingXml.test1;
import com.example.autowiringUsingXml.test2;
@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		Object student = context.getBean("student");
		System.out.println(student);
		Employee emp =(Employee) context.getBean("emp");
		System.out.println(emp.getName());
		System.out.println(emp.getAddresses());
		System.out.println(emp.getCourses());
		System.out.println(emp.getPhone());
		//TODO yha pe ab class a and class b ke sath khelenge.
		a temp = (a)context.getBean("firstperson");
		System.out.println(temp.getOb().getY());
		System.out.println(temp.getX());
		//TODO yha pe shru hota he constructor injecton
		person pp = (person) context.getBean("ekAadmi");
		System.out.println(pp);
		//TODO yha pe Autowiring ka kam kia ja rha he buddy
		test1 tt = (test1) context.getBean("phela");
		System.out.println(tt);



	}

}
