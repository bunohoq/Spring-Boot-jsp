package com.test.jsp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {

	@GetMapping("/test.do")
	public String test() {
		
		//viewResolver(servlet-context.xml)
		//- "/WEB-INF/views/"
		//- ".jsp"
		return "test";
	}
	
}
