package com.fsad.skill14.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SpaController {

	@GetMapping(value = { "/", "/login", "/register", "/home", "/profile" })
	public String forward() {
		return "forward:/index.html";
	}
}
