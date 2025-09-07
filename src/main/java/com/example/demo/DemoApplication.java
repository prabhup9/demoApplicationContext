package com.example.demo;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args)
    {

       ApplicationContext ctx =  SpringApplication.run(DemoApplication.class, args);
       //Dev dev = null; -->> null pointer exception
      /* Dev dev = ctx.getBean(Dev.class);
       dev.compile();*/

        Dev dev = ctx.getBean(Dev.class);

        dev.build();

    }

}
