package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class Dev{

    //@Qualifier("")
    @Autowired
    @Qualifier("laptop")
    Computer comp;

    /*Dev(Laptop lap){
        this.comp = lap;
    }*/

    public void build(){
        comp.build();
        System.out.println("Building in  dev");
    }

    public void compile(){
        comp.build();
        System.out.println("Hello world compile, welcome to prabhu's awesome world");
    }
}
