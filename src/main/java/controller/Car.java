package controller;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class Car {
	
	public static void main(String[] args) {
		
		ApplicationContext c1=new AnnotationConfigApplicationContext(Myconfig.class);
		Engine e1=c1.getBean(Engine.class);
		e1.send();
	}
}
