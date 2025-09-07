package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Computer{

    public void build(){

        System.out.println("building in desktop");
    }


}
