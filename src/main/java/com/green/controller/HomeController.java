package com.green.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {
	
	// http://localhost:8080
	@RequestMapping("/")
	public  String  home2( ) {
		return  "home2";   // jsp 파일을 찾는다
	}
	
}






