package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    static void main() {
        Employee e = new Employee();
        e.setEmpno(10);
        e.setEname("Tom");
        e.setProject(new Project(100,"REACT"));
        IO.println(e.toString());

        IO.println("---------------using spring------------------");

        ApplicationContext ctx = new ClassPathXmlApplicationContext("biebari.xml");
        IO.println("----core container is ready ...."+ctx);
        Employee e1= (Employee)ctx.getBean("r1");
        IO.println(e1.getEname()+" works in the project "+e1.getProject().getProjTech());

        IO.println("---------------using spring with collection------------------");

        Manager mm=(Manager)ctx.getBean("m1");
        mm.getSkills().forEach(skills-> IO.println(skills.toUpperCase()));
        mm.getEmails().forEach(emails-> IO.println(emails.toUpperCase()));

        mm.getSalaryDetails().entrySet().forEach(entry-> IO.println(entry.getKey()+"   "+entry.getValue()));

        IO.println("---------------using spring with JDBC------------------");

        JdbcTest jj=(JdbcTest)ctx.getBean("baba");
        jj.createTable();



    }
}
