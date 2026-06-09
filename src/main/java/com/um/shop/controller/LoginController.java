package com.um.shop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class LoginController {
    


    @PostMapping("/login")
    public String postMethodName(
        @RequestParam("loginId") String loginId,
        @RequestParam("password") String password 
    ) {
        //RequestParam은 클라이언트가 보낸 변수를 저장한다.
        //String password 저장할 변수명
        System.out.println(loginId+password);
    
        
        return "main/index";
    }
    
}
