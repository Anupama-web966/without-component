package com.example.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.studyeasyy.Corolla;
import org.studyeasyy.Swift;
import org.studyeasy.interfaces.Car;

@ComponentScan(basePackages="org.studyeasyy")
public class WithoutcompoApplication{

        public static void main(String[] args) {
                //Car swift = new Swift();
                //Car corolla = new Corolla();
                
                //System.out.println(swift.specs());
                //System.out.println(corolla.specs());
                
        
                //Car myCar = new Swift();
                //System.out.println(myCar.specs());
                
                AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(WithoutcompoApplication.class);
                
                Car myCar = context.getBean("corolla",Car.class);
                System.out.println(myCar.specs());
                context.close();
                
        } 

}
