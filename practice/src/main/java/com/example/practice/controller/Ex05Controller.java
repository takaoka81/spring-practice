package com.example.practice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ex05")
public class Ex05Controller {

    @RequestMapping("")
    public String index(){
        return "practice59/ex-05";
    }

    @RequestMapping("/receive-hobby")
    public String receiveHobby(String hobby){
        System.out.println("趣味は" + hobby + "です");
        return "practice59/finished";
    }

}
