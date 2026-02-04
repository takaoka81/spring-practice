package com.example.practice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ex04")
public class Ex04Controller {

    /**
     * ログイン画面を表示する
     * 
     * @return
     */
    @RequestMapping("")
    public String index() {
        return "practice59/ex-04";
    }

    /**
     * ログイン結果結果画面を表示する　 
     * 
     * 
     * @return メールアドレスとパスワードが正しい時は成功画面を表示する　br
     * メールアドレスとパスワードが間違っている時は失敗画面を表示する
     */
    @RequestMapping("/result")
    public String showResult(String email, String password){
        if("abc@gmail.com".equals(email) && "abc".equals(password)){
            return "practice59/ex-04-success";
        }else {
            return "practice59/ex-04-failure";
        }
    }
}
